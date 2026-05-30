#!/bin/sh

set -e

host="$1"
shift
port="$1"
shift
cmd="$@"

until nc -z "$host" "$port"; do
  >&2 echo "Сервис $host:$port ещё не готов - ожидание..."
  sleep 2
done

>&2 echo "Сервис $host:$port готов - запускаем приложение"
exec $cmd