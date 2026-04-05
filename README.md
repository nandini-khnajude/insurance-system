# Insurance Policy Management System

##  Project Description
This is a backend application built using Spring Boot. It allows users to browse insurance policies, purchase them, and submit claims. Admin can approve or reject claims.

##  Features
- View insurance policies
- Purchase policy
- Submit claims
- Claim approval system

##  Tech Stack
- Java
- Spring Boot
- MySQL
- JPA (Hibernate)

##  How to Run
1. Clone the repository
2. Open in IntelliJ
3. Configure MySQL in application.properties
4. Run the application
5. Test APIs using Postman

##  API Endpoints
- GET /policies
- POST /policies
- POST /purchase/{userId}/{policyId}
- POST /claims/{purchaseId}
- PUT /claims/{claimId}

##  Author
Nandini Khanjude
