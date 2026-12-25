# MediCare AI – AI-Powered Healthcare Application on AWS

**Developed by:** Yathish Gowda M.  
**GitHub:** https://github.com/yathish984  
**AWS Region:** us-east-1 (N. Virginia)

---

## 1. Project Overview

MediCare AI is a cloud-based healthcare web application developed using Java Spring Boot and integrated with Amazon Bedrock.

The project aims to provide a healthcare platform with medicine-related information, a web interface, and AI-powered question answering.

The application uses AWS services for cloud infrastructure, networking, static content delivery, and AI integration.

## 2. Technology Stack

| Category | Technologies |
|---|---|
| Programming Languages | Java, HTML, CSS, JavaScript |
| Backend | Java 17, Spring Boot |
| Database | MySQL, Spring Data JPA |
| AI Integration | Amazon Bedrock, AWS SDK for Java |
| Cloud Platform | AWS |
| Compute | Amazon EC2 |
| Storage | Amazon S3 |
| CDN | Amazon CloudFront |
| Networking | Amazon VPC |
| Database Hosting | Amazon RDS (deployment to be verified) |
| Containerization | Docker |
| Build Tool | Maven |
| Version Control | Git and GitHub |

## 3. Main Features

- Healthcare web application interface.
- Medicine browsing interface.
- Medicine-related API integration.
- AI chatbot using Amazon Bedrock.
- REST API development using Spring Boot.
- MySQL database configuration.
- Docker-based application packaging.
- AWS cloud deployment architecture.

## 4. Project Structure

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

## 5. Backend Development – Java Spring Boot

The backend is developed using Java 17 and Spring Boot.

Responsibilities:
- Handle HTTP requests.
- Expose REST APIs.
- Integrate with Amazon Bedrock.
- Connect to the MySQL database.
- Process frontend requests.

### AI API Endpoint

```text
POST /api/ai/ask
```

Example request:

```json
{
  "question": "What information should I know before using a medicine?"
}
```

The backend sends the question to the AI service and returns the generated response.

## 6. Amazon Bedrock Integration

Amazon Bedrock is used to integrate AI-powered question answering.

**Configuration:**
- AWS Region: us-east-1
- Model ID: us.amazon.nova-lite-v1:0
- SDK: AWS SDK for Java
- API: Bedrock Converse API

### AI Request Flow

1. User enters a question in the website.
2. Frontend sends a request to the Spring Boot backend.
3. AIController receives the request.
4. BedrockService communicates with Amazon Bedrock.
5. Amazon Bedrock generates a response.
6. Backend returns the response to the frontend.

**Security:** Use an IAM role with the required Bedrock permissions. Never commit AWS access keys to GitHub.

**Medical disclaimer:** AI-generated responses are informational only and must not replace professional medical advice, diagnosis, or treatment.

## 7. AWS Cloud Architecture

### AWS Services and Their Purpose

| AWS Service | Purpose |
|---|---|
| Amazon VPC | Isolated cloud networking |
| Amazon EC2 | Application hosting |
| Amazon S3 | Frontend static file storage |
| Amazon CloudFront | Content delivery |
| Amazon RDS | Managed MySQL database |
| Application Load Balancer | Distributes incoming application traffic |
| Amazon Bedrock | AI-powered question answering |
| AWS IAM | Access management |

### Architecture Diagram

```text
                  USERS
                    |
                    v
              CLOUDFRONT
                    |
                    v
                AMAZON S3
             (Frontend Files)
                    |
                    v
             SPRING BOOT API
              (EC2 / 8080)
                    |
             +------+------+
             |             |
             v             v
          AMAZON RDS   AMAZON BEDROCK
            MySQL        AI Service
```

This is the intended architecture. Actual connectivity and deployment of each service must be verified before considering the complete architecture operational.

## 8. Amazon VPC Configuration

**VPC Name:** MediCare-VPC  
**Region:** us-east-1

Purpose:
- Provide isolated networking.
- Organize public and private subnets.
- Control network traffic.
- Connect application and database resources securely.

### Recommended Network Design

- Public subnet: Load Balancer and internet-facing components.
- Private application subnet: Backend EC2 instances.
- Private database subnet: RDS MySQL.
- Internet Gateway: Internet connectivity for public resources.
- Route Tables: Control subnet traffic.
- Security Groups: Control inbound and outbound traffic.

## 9. Amazon EC2 Deployment

EC2 provides virtual servers for hosting the Java Spring Boot application.

### Deployment Process

1. Launch an EC2 instance.
2. Configure the security group.
3. Install Java 17.
4. Install or use Maven.
5. Upload the Spring Boot JAR.
6. Configure environment variables.
7. Start the application.
8. Test the backend API.

### Application Port

```text
8080
```

Example Linux commands:

```bash
sudo apt update
sudo apt install openjdk-17-jdk -y
java -version
```

Run the application:

```bash
java -jar medicare-backend.jar
```

The actual deployment commands may vary depending on the EC2 operating system.

## 10. Amazon S3 – Frontend Hosting

S3 is used to store static frontend files.

Example bucket:

```text
medicare-ai-frontend-yathish984-2026
```

Frontend files may include:
- index.html
- CSS files
- JavaScript files
- Images and other static assets

The bucket can be connected to CloudFront using Origin Access Control (OAC) so that users access content through the distribution rather than directly accessing the bucket publicly.

## 11. Amazon CloudFront – Content Delivery

CloudFront distributes frontend content to users through edge locations.

Example distribution name:

```text
MediCare-Frontend-OAC
```

Benefits:
- Faster content delivery.
- HTTPS support.
- Integration with S3.
- Reduced latency for frontend content.

## 12. Amazon RDS – MySQL Database

Amazon RDS can host the application's MySQL database.

Database configuration in the backend uses:
- Database name: medicare_db
- Port: 3306
- Username: Configured through application settings
- Password: Supplied securely using DB_PASSWORD

Example environment variable:

```bash
export DB_PASSWORD="your_database_password"
```

The database should be placed in private subnets and should allow connections only from the application security group.

**Deployment status must be confirmed in the AWS console.**

## 13. Application Load Balancer

An Application Load Balancer can distribute incoming application requests across multiple backend EC2 instances.

Recommended traffic flow:

```text
Users
  |
  v
Application Load Balancer
  |
  +------ EC2 Instance 1
  |
  +------ EC2 Instance 2
  |
  +------ EC2 Instance 3
```

Recommended configuration:
- Listener: HTTP 80 and HTTPS 443.
- Target group: Backend EC2 instances.
- Application port: 8080.
- Health check: Application health endpoint.

The Load Balancer and target group must be created and tested before marking this component as deployed.

## 14. AWS Security Group Configuration

Recommended security group design:

| Security Group | Inbound Rule | Source |
|---|---|---|
| MediCare-ALB-SG | HTTP 80 | 0.0.0.0/0 |
| MediCare-ALB-SG | HTTPS 443 | 0.0.0.0/0 |
| MediCare-App-SG | TCP 8080 | MediCare-ALB-SG |
| MediCare-DB-SG | TCP 3306 | MediCare-App-SG |

Additional security:
- Restrict SSH access to your own trusted IP.
- Do not expose MySQL publicly.
- Use IAM roles.
- Store secrets outside GitHub.
- Enable HTTPS for production access.

These are recommended rules, not confirmation of the current security group configuration.

## 15. Docker Configuration

The project includes a Dockerfile.

Build the Maven JAR first:

```bash
mvn clean package
```

Build the Docker image:

```bash
docker build -t medicare-ai .
```

Run the container:

```bash
docker run -p 8080:8080 -e DB_PASSWORD="your_database_password" medicare-ai
```

## 16. Run the Project Locally

### Step 1: Clone Repository

```bash
git clone https://github.com/yathish984/medicare-ai.git
cd medicare-ai
```

### Step 2: Configure Database Password

PowerShell:

```powershell
$env:DB_PASSWORD="your_database_password"
```

### Step 3: Build Application

Windows:

```powershell
.\mvnw.cmd clean package
```

Linux:

```bash
./mvnw clean package
```

### Step 4: Run Application

```bash
java -jar target/*.jar
```

### Step 5: Open Application

```text
http://localhost:8080
```

Make sure the configured database is reachable and AWS credentials and permissions are available when testing the Bedrock integration.

## 17. Testing

Recommended testing activities:

- Test the Spring Boot application startup.
- Test the AI API endpoint.
- Verify Amazon Bedrock permissions.
- Test MySQL database connectivity.
- Verify frontend loading.
- Test S3 and CloudFront integration.
- Test EC2 application access.
- Test Load Balancer health checks.
- Verify security group rules.

## 18. Deployment Status

Update this table only after checking the actual AWS resources.

| Component | Status |
|---|---|
| Java Spring Boot source code | Available in repository |
| Amazon Bedrock integration | Implemented in source; live test pending |
| VPC | Created; verify configuration |
| EC2 | Created; verify deployment |
| S3 | Created; verify frontend hosting |
| CloudFront | Created; verify distribution |
| RDS | Deployment to be verified |
| Load Balancer | Deployment to be verified |
| Docker | Dockerfile available; build test pending |

## 19. Future Enhancements

- Complete AWS cloud deployment.
- Configure Application Load Balancer.
- Complete RDS database integration.
- Add secure user authentication and authorization.
- Improve AI response validation.
- Configure application monitoring.
- Add automated CI/CD using Jenkins.
- Add production logging and error handling.

## 20. Author

**Yathish Gowda M.**

GitHub: https://github.com/yathish984

Project Repository: https://github.com/yathish984/medicare-ai

---

**MediCare AI – Building a Smarter Healthcare Experience with Java, AI and AWS.**
