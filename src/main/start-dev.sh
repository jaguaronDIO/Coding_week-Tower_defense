# start-dev.sh
#!/bin/bash
cd backend && mvn spring-boot:run &
cd frontend && npm run dev &
wait