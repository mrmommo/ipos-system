FROM mcr.microsoft.com/mssql/server:2022-latest

USER root

COPY init.sql /docker-entrypoint-initdb.d/init.sql
COPY docker-entrypoint.sh /usr/local/bin/docker-entrypoint.sh

RUN chmod +x /usr/local/bin/docker-entrypoint.sh

USER mssql

ENTRYPOINT ["/usr/local/bin/docker-entrypoint.sh"]
