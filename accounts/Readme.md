1. git clone https://github.com/your-username/accounts.git
cd accounts

2. Build & Run

mvn clean install
mvn spring-boot:run

3. Access the API

API runs at: http://localhost:8080

Example Endpoints of account microservice:

POST /api/create

POST /api/fetch

POST /api/update

POST /api/delete
4.Tech Stack
- **Language:** Java 17  
- **Framework:** Spring Boot 3  
- **Build Tool:** Maven  
- **Database:** H2 (dev) / MySQL (prod-ready)  