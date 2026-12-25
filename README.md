# MediCare AI – AWS Cloud-Based Healthcare Application

MediCare AI is a cloud-based healthcare application developed using Java Spring Boot and AWS services. The project aims to provide healthcare information and AI-powered assistance through Amazon Bedrock.

## Project Overview

MediCare AI combines backend application development, cloud infrastructure, and generative AI to create a healthcare information platform.

### Key Objectives
- Provide a healthcare information platform.
- Integrate AI-powered assistance using Amazon Bedrock.
- Develop REST APIs using Java Spring Boot.
- Host frontend resources using AWS services.
- Use cloud infrastructure to support application deployment.

## Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java, Spring Boot |
| Frontend | HTML, CSS, JavaScript / React (as implemented) |
| Database | MySQL (if configured) |
| AI Integration | Amazon Bedrock |
| Cloud Platform | AWS |
| Compute | Amazon EC2 |
| Storage | Amazon S3 |
| Content Delivery | Amazon CloudFront |
| Networking | Amazon VPC |
| Containerization | Docker |
| Build Tool | Maven |
| Version Control | Git and GitHub |

## AWS Architecture

The project uses or is designed around the following AWS services:

1. **Amazon VPC** – Provides network isolation for cloud resources.
2. **Amazon EC2** – Hosts application components.
3. **Amazon S3** – Stores frontend application files and static assets.
4. **Amazon CloudFront** – Delivers frontend content through a content delivery network.
5. **Amazon Bedrock** – Provides foundation model capabilities for AI-powered responses.
6. **AWS IAM** – Manages access permissions for AWS resources.

Additional services such as Application Load Balancer, Amazon RDS, and Elastic Beanstalk can be documented when configured.

## Amazon Bedrock Integration

The backend includes Bedrock-related components:

- `AIController.java`
- `BedrockService.java`

These components are intended to connect the Spring Boot application with Amazon Bedrock and handle AI-related requests.

## Project Structure

```text
medicare-ai/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/medicare/backend/
│       │       ├── controller/
│       │       │   └── AIController.java
│       │       └── service/
│       │           └── BedrockService.java
│       └── resources/
│           ├── application.properties
│           └── static/
│               └── index.html
├── aws/
│   ├── architecture/
│   ├── bedrock/
│   ├── ec2/
│   ├── s3/
│   ├── cloudfront/
│   └── vpc/
├── Dockerfile
├── mvnw
├── pom.xml
└── README.md
```

Adjust this structure to match the actual folders in the repository.

## Running the Backend Locally

### Prerequisites
- Java JDK
- Maven
- Git

### Clone the repository

```bash
git clone https://github.com/yathish984/medicare-ai.git
cd medicare-ai
```

### Build the application

```bash
./mvnw clean package
```

On Windows:

```bash
mvnw.cmd clean package
```

### Run the application

```bash
./mvnw spring-boot:run
```

Configure required database and AWS settings using environment variables before running.

## Security

- Do not commit AWS access keys or secret keys.
- Do not commit database passwords.
- Use IAM roles where possible.
- Keep sensitive configuration in environment variables.
- Do not upload real patient information.

## Project Status

Development and AWS integration are in progress. Update the status of each AWS service based on the actual deployed configuration.

## Author

**Yathish Gowda M.**

GitHub: https://github.com/yathish984

LinkedIn: https://www.linkedin.com/in/yathish984/

## Disclaimer

MediCare AI is an educational and development project. AI-generated information is not a substitute for professional medical diagnosis or treatment.
