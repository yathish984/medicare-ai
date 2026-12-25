# MediCare AI – AI-Powered Healthcare Application

MediCare AI is a Java Spring Boot healthcare web application designed to provide medicine-related information and AI-powered question answering using Amazon Bedrock.

## Project Overview

The application combines a web-based healthcare interface, a Java Spring Boot backend, and AWS AI services.

## Technology Stack

**Backend**
- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security dependencies
- Maven
- MySQL

**Frontend**
- HTML
- CSS
- JavaScript

**AWS Services**
- Amazon Bedrock
- Amazon EC2
- Amazon S3
- Amazon CloudFront
- Amazon VPC
- Amazon RDS (planned / subject to deployment verification)

**Other Tools**
- Git and GitHub
- Docker

## Main Features

- Healthcare web interface
- Medicine browsing interface
- Medicine-related API integration
- AI chatbot integration with Amazon Bedrock
- Java REST API backend
- MySQL database configuration
- Docker-based application packaging

## AI Integration

The backend uses the AWS SDK for Java to communicate with Amazon Bedrock.

- API endpoint: `POST /api/ai/ask`
- AWS Region: `us-east-1`
- Model ID: `us.amazon.nova-lite-v1:0`

The AI service processes submitted questions and returns generated responses.

**Important:** AI responses are informational and are not a replacement for professional medical advice, diagnosis, or treatment.

## Project Structure

```text
medicare-ai/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/medicare/backend/
│       │       ├── controller/
│       │       │   └── AIController.java
│       │       ├── service/
│       │       │   └── BedrockService.java
│       │       └── MedicareBackendApplication.java
│       └── resources/
│           ├── application.properties
│           └── static/
│               └── index.html
├── Dockerfile
├── pom.xml
├── mvnw
├── .gitignore
└── README.md
```

## Prerequisites

- Java 17
- Maven or the included Maven Wrapper
- MySQL database
- AWS account with appropriate Bedrock permissions

## Run the Application Locally

### 1. Clone the repository

```bash
git clone https://github.com/yathish984/medicare-ai.git
cd medicare-ai
```

### 2. Configure the database password

Set the `DB_PASSWORD` environment variable before starting the application.

PowerShell:

```powershell
$env:DB_PASSWORD="your_database_password"
```

Make sure the configured MySQL database endpoint and database name in `application.properties` are correct and reachable.

### 3. Build the application

Windows:

```powershell
.\mvnw.cmd clean package
```

Linux:

```bash
./mvnw clean package
```

### 4. Run the application

Windows:

```powershell
java -jar target/*.jar
```

Linux:

```bash
java -jar target/*.jar
```

Open:

```text
http://localhost:8080
```

## AI API Testing

Endpoint:

```text
POST http://localhost:8080/api/ai/ask
```

Example JSON request:

```json
{
  "question": "What information should I know before using a medicine?"
}
```

The API returns the submitted question and the AI-generated answer.

## Docker

Build the Maven application first, then build the Docker image:

```bash
docker build -t medicare-ai .
```

Run:

```bash
docker run -p 8080:8080 -e DB_PASSWORD="your_database_password" medicare-ai
```

AWS credentials and permissions should be configured securely. For EC2 deployments, use an appropriate IAM instance role instead of hardcoding AWS access keys.

## AWS Deployment Documentation

AWS infrastructure documentation will be maintained separately as deployment steps are completed and verified.

Planned documentation areas:

- VPC and networking
- EC2 application deployment
- S3 frontend hosting
- CloudFront distribution
- RDS database
- Load Balancer
- Amazon Bedrock integration

## Security Considerations

- Do not commit database passwords or AWS access keys.
- Use IAM roles and least-privilege permissions.
- Restrict frontend CORS access to trusted domains.
- Review database access and security group rules.
- Review database schema and SQL logging settings before production deployment.

## Project Status

This project is under development. Features and AWS deployment components should be considered completed only after implementation and testing.

## Author

**Yathish Gowda M.**

GitHub: https://github.com/yathish984

