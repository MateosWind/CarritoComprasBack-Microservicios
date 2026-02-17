#!/bin/bash
set -e
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "postgres" <<-EOSQL
    CREATE DATABASE ventas_service;
    CREATE DATABASE productos_service;
    CREATE DATABASE carrito_c_service;
EOSQL
