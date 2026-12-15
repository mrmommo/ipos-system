#!/bin/bash

set -e

SQLCMD="/opt/mssql-tools18/bin/sqlcmd"
SQLSERVER_PID=""

cleanup() {
    if [ -n "$SQLSERVER_PID" ]; then
        kill -TERM "$SQLSERVER_PID" 2>/dev/null || true
        wait "$SQLSERVER_PID" 2>/dev/null || true
    fi
}

trap cleanup TERM INT

/opt/mssql/bin/sqlservr &
SQLSERVER_PID=$!

for attempt in $(seq 1 60); do
    if "$SQLCMD" -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -Q "SELECT 1" -C -b >/dev/null 2>&1; then
        break
    fi

    if [ "$attempt" -eq 60 ]; then
        echo "SQL Server did not become ready in time." >&2
        cleanup
        exit 1
    fi

    sleep 2
done

"$SQLCMD" -S localhost -U sa -P "$MSSQL_SA_PASSWORD" -d master -i /docker-entrypoint-initdb.d/init.sql -C -b

wait "$SQLSERVER_PID"
