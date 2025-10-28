docker run --name planner-postgres  \
-e POSTGRES_USER=planner \
-e POSTGRES_PASSWORD=planner \
-p 5678:5432 \
postgres:18-alpine
