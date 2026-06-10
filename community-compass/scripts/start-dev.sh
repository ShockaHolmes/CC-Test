#!/bin/sh
set -eu

ROOT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
STATE_DIR=${COMMUNITY_COMPASS_STATE_DIR:-/tmp/community-compass-dev}
PID_FILE="$STATE_DIR/pids"
JAVA_LOG="$STATE_DIR/backend-java.log"
PYTHON_LOG="$STATE_DIR/backend-python.log"
FRONTEND_LOG="$STATE_DIR/frontend.log"
JAVA_PORT=${JAVA_PORT:-8090}
PYTHON_PORT=${PYTHON_PORT:-8001}
FRONTEND_PORT=${FRONTEND_PORT:-5173}

mkdir -p "$STATE_DIR"

require_cmd() {
    if ! command -v "$1" >/dev/null 2>&1; then
        echo "Missing required command: $1" >&2
        exit 1
    fi
}

choose_python() {
    for candidate in python3.13 python3.12 python3.11 python3; do
        if command -v "$candidate" >/dev/null 2>&1; then
            "$candidate" -c 'import sys; raise SystemExit(0 if (sys.version_info.major, sys.version_info.minor) <= (3, 13) else 1)' >/dev/null 2>&1 || continue
            printf '%s\n' "$candidate"
            return 0
        fi
    done

    echo "No supported Python found. Install Python 3.11, 3.12, or 3.13." >&2
    exit 1
}

is_pid_running() {
    pid=$1
    kill -0 "$pid" >/dev/null 2>&1
}

is_port_in_use() {
    port=$1
    lsof -nP -iTCP:"$port" -sTCP:LISTEN >/dev/null 2>&1
}

pid_for_port() {
    port=$1
    lsof -nP -t -iTCP:"$port" -sTCP:LISTEN 2>/dev/null | head -n 1
}

wait_for_http() {
    name=$1
    url=$2
    attempts=${3:-60}

    count=0
    while [ "$count" -lt "$attempts" ]; do
        if curl -fsS "$url" >/dev/null 2>&1; then
            return 0
        fi
        count=$((count + 1))
        sleep 1
    done

    echo "$name did not become ready: $url" >&2
    return 1
}

write_pids() {
    cat > "$PID_FILE" <<EOF
JAVA_PID=$JAVA_PID
PYTHON_PID=$PYTHON_PID
FRONTEND_PID=$FRONTEND_PID
EOF
}

refresh_pids_from_ports() {
    JAVA_PID=$(pid_for_port "$JAVA_PORT" || true)
    PYTHON_PID=$(pid_for_port "$PYTHON_PORT" || true)
    FRONTEND_PID=$(pid_for_port "$FRONTEND_PORT" || true)
    write_pids
}

services_healthy() {
    curl -fsS "http://127.0.0.1:$JAVA_PORT/api/resources" >/dev/null 2>&1 && \
        curl -fsS "http://127.0.0.1:$PYTHON_PORT/" >/dev/null 2>&1 && \
        curl -fsS "http://127.0.0.1:$FRONTEND_PORT/" >/dev/null 2>&1
}

cleanup_on_error() {
    if [ -n "${FRONTEND_PID:-}" ] && is_pid_running "$FRONTEND_PID"; then
        kill "$FRONTEND_PID" >/dev/null 2>&1 || true
    fi
    if [ -n "${PYTHON_PID:-}" ] && is_pid_running "$PYTHON_PID"; then
        kill "$PYTHON_PID" >/dev/null 2>&1 || true
    fi
    if [ -n "${JAVA_PID:-}" ] && is_pid_running "$JAVA_PID"; then
        kill "$JAVA_PID" >/dev/null 2>&1 || true
    fi
}

if [ -f "$PID_FILE" ]; then
    . "$PID_FILE"
    JAVA_RUNNING=0
    PYTHON_RUNNING=0
    FRONTEND_RUNNING=0

    if [ -n "${JAVA_PID:-}" ] && is_pid_running "$JAVA_PID"; then
        JAVA_RUNNING=1
    fi
    if [ -n "${PYTHON_PID:-}" ] && is_pid_running "$PYTHON_PID"; then
        PYTHON_RUNNING=1
    fi
    if [ -n "${FRONTEND_PID:-}" ] && is_pid_running "$FRONTEND_PID"; then
        FRONTEND_RUNNING=1
    fi

    if [ "$JAVA_RUNNING" -eq 1 ] && [ "$PYTHON_RUNNING" -eq 1 ] && [ "$FRONTEND_RUNNING" -eq 1 ]; then
        echo "Community Compass dev stack is already running." >&2
        echo "Frontend: http://127.0.0.1:$FRONTEND_PORT" >&2
        echo "Java API: http://127.0.0.1:$JAVA_PORT/api" >&2
        echo "Python AI: http://127.0.0.1:$PYTHON_PORT" >&2
        if command -v open >/dev/null 2>&1; then
            open "http://127.0.0.1:$FRONTEND_PORT" >/dev/null 2>&1 || true
        fi
        exit 0
    fi

    if services_healthy; then
        refresh_pids_from_ports
        echo "Community Compass dev stack is already running." >&2
        echo "Frontend: http://127.0.0.1:$FRONTEND_PORT" >&2
        echo "Java API: http://127.0.0.1:$JAVA_PORT/api" >&2
        echo "Python AI: http://127.0.0.1:$PYTHON_PORT" >&2
        if command -v open >/dev/null 2>&1; then
            open "http://127.0.0.1:$FRONTEND_PORT" >/dev/null 2>&1 || true
        fi
        exit 0
    fi

    if [ "$JAVA_RUNNING" -eq 1 ] || [ "$PYTHON_RUNNING" -eq 1 ] || [ "$FRONTEND_RUNNING" -eq 1 ]; then
        echo "Detected partially running stack. Cleaning up stale processes before restart..." >&2
        if [ "$FRONTEND_RUNNING" -eq 1 ]; then
            kill "$FRONTEND_PID" >/dev/null 2>&1 || true
        fi
        if [ "$PYTHON_RUNNING" -eq 1 ]; then
            kill "$PYTHON_PID" >/dev/null 2>&1 || true
        fi
        if [ "$JAVA_RUNNING" -eq 1 ]; then
            kill "$JAVA_PID" >/dev/null 2>&1 || true
        fi
        rm -f "$PID_FILE"
    fi
fi

require_cmd java
require_cmd npm
require_cmd curl
require_cmd lsof

PYTHON_CMD=$(choose_python)

# Start local Postgres container when Docker Compose is available.
# The Java app can still run with H2, so this is best-effort.
if command -v docker >/dev/null 2>&1; then
    if docker compose version >/dev/null 2>&1; then
        docker compose -f "$ROOT_DIR/docker-compose.yml" up -d postgres >/dev/null
    fi
fi

if is_port_in_use "$JAVA_PORT"; then
    echo "Port $JAVA_PORT is already in use. Set JAVA_PORT to a free port and rerun." >&2
    exit 1
fi

if is_port_in_use "$PYTHON_PORT"; then
    echo "Port $PYTHON_PORT is already in use. Set PYTHON_PORT to a free port and rerun." >&2
    exit 1
fi

if is_port_in_use "$FRONTEND_PORT"; then
    echo "Port $FRONTEND_PORT is already in use. Set FRONTEND_PORT to a free port and rerun." >&2
    exit 1
fi

if [ ! -x "$ROOT_DIR/backend-java/mvnw" ]; then
    chmod +x "$ROOT_DIR/backend-java/mvnw"
fi

if [ -d "$ROOT_DIR/backend-python/.venv" ]; then
    VENV_VERSION=$(
        "$ROOT_DIR/backend-python/.venv/bin/python" -c 'import sys; print(f"{sys.version_info.major}.{sys.version_info.minor}")' 2>/dev/null || true
    )
    SELECTED_VERSION=$(
        "$PYTHON_CMD" -c 'import sys; print(f"{sys.version_info.major}.{sys.version_info.minor}")'
    )
    if [ "$VENV_VERSION" != "$SELECTED_VERSION" ]; then
        rm -rf "$ROOT_DIR/backend-python/.venv"
    fi
fi

if [ ! -d "$ROOT_DIR/backend-python/.venv" ]; then
    "$PYTHON_CMD" -m venv "$ROOT_DIR/backend-python/.venv"
fi

if ! "$ROOT_DIR/backend-python/.venv/bin/python" -c 'import fastapi, uvicorn' >/dev/null 2>&1; then
    "$ROOT_DIR/backend-python/.venv/bin/pip" install -r "$ROOT_DIR/backend-python/requirements.txt"
fi

if [ ! -d "$ROOT_DIR/frontend/node_modules" ]; then
    npm --prefix "$ROOT_DIR/frontend" install
fi

if [ ! -f "$ROOT_DIR/frontend/.env" ] && [ -f "$ROOT_DIR/frontend/.env.example" ]; then
    cp "$ROOT_DIR/frontend/.env.example" "$ROOT_DIR/frontend/.env"
fi

trap cleanup_on_error INT TERM HUP

nohup "$ROOT_DIR/backend-java/mvnw" -f "$ROOT_DIR/backend-java/pom.xml" spring-boot:run -Dspring-boot.run.arguments="--server.port=$JAVA_PORT" > "$JAVA_LOG" 2>&1 &
JAVA_PID=$!

nohup "$ROOT_DIR/backend-python/.venv/bin/python" -m uvicorn app.main:app --app-dir "$ROOT_DIR/backend-python" --reload --port "$PYTHON_PORT" > "$PYTHON_LOG" 2>&1 &
PYTHON_PID=$!

nohup sh -c "cd '$ROOT_DIR/frontend' && npm run dev -- --host 127.0.0.1 --port '$FRONTEND_PORT'" > "$FRONTEND_LOG" 2>&1 &
FRONTEND_PID=$!

write_pids

wait_for_http "Java backend" "http://127.0.0.1:$JAVA_PORT/api/resources"
wait_for_http "Python AI service" "http://127.0.0.1:$PYTHON_PORT/"
wait_for_http "Frontend" "http://127.0.0.1:$FRONTEND_PORT/"

refresh_pids_from_ports

trap - INT TERM HUP

echo "Community Compass is running."
echo "Frontend: http://127.0.0.1:$FRONTEND_PORT"
echo "Java API: http://127.0.0.1:$JAVA_PORT/api"
echo "Python AI: http://127.0.0.1:$PYTHON_PORT"
echo "Logs: $STATE_DIR"

if command -v open >/dev/null 2>&1; then
    open "http://127.0.0.1:$FRONTEND_PORT" >/dev/null 2>&1 || true
fi