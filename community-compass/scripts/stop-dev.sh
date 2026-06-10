#!/bin/sh
set -eu

STATE_DIR=${COMMUNITY_COMPASS_STATE_DIR:-/tmp/community-compass-dev}
PID_FILE="$STATE_DIR/pids"
JAVA_PORT=${JAVA_PORT:-8090}
PYTHON_PORT=${PYTHON_PORT:-8001}
FRONTEND_PORT=${FRONTEND_PORT:-5173}

if [ -f "$PID_FILE" ]; then
    . "$PID_FILE"
fi

stop_pid() {
    pid=$1
    name=$2
    if [ -n "$pid" ] && kill -0 "$pid" >/dev/null 2>&1; then
        kill "$pid" >/dev/null 2>&1 || true
        echo "Stopped $name ($pid)"
    fi
}

stop_port_listeners() {
    port=$1
    name=$2
    pids=$(lsof -nP -t -iTCP:"$port" -sTCP:LISTEN 2>/dev/null || true)
    if [ -n "$pids" ]; then
        for pid in $pids; do
            if kill -0 "$pid" >/dev/null 2>&1; then
                kill "$pid" >/dev/null 2>&1 || true
                echo "Stopped $name on port $port ($pid)"
            fi
        done
    fi
}

stop_pid "${FRONTEND_PID:-}" "frontend"
stop_pid "${PYTHON_PID:-}" "python service"
stop_pid "${JAVA_PID:-}" "java backend"

stop_port_listeners "$FRONTEND_PORT" "frontend"
stop_port_listeners "$PYTHON_PORT" "python service"
stop_port_listeners "$JAVA_PORT" "java backend"

if [ ! -f "$PID_FILE" ] && ! lsof -nP -iTCP:"$FRONTEND_PORT" -sTCP:LISTEN >/dev/null 2>&1 && ! lsof -nP -iTCP:"$PYTHON_PORT" -sTCP:LISTEN >/dev/null 2>&1 && ! lsof -nP -iTCP:"$JAVA_PORT" -sTCP:LISTEN >/dev/null 2>&1; then
    echo "No running Community Compass dev stack found."
fi

rm -f "$PID_FILE"