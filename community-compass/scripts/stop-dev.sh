#!/bin/sh
set -eu

STATE_DIR=${COMMUNITY_COMPASS_STATE_DIR:-/tmp/community-compass-dev}
PID_FILE="$STATE_DIR/pids"

if [ ! -f "$PID_FILE" ]; then
    echo "No running Community Compass dev stack found."
    exit 0
fi

. "$PID_FILE"

stop_pid() {
    pid=$1
    name=$2
    if [ -n "$pid" ] && kill -0 "$pid" >/dev/null 2>&1; then
        kill "$pid" >/dev/null 2>&1 || true
        echo "Stopped $name ($pid)"
    fi
}

stop_pid "${FRONTEND_PID:-}" "frontend"
stop_pid "${PYTHON_PID:-}" "python service"
stop_pid "${JAVA_PID:-}" "java backend"

rm -f "$PID_FILE"