# aws-springboot-postgresql-deployment
Deploying Spring Boot application with PostgreSQL on AWS EC2, Application Load Balancer and HTTPS

# AWS Cloud Deployment – Spring Boot & PostgreSQL

## 1. Project Overview

This project demonstrates the deployment of a Java Spring Boot application on Amazon Web Services (AWS), using two separate EC2 instances for application hosting and database management.

The application is exposed through an AWS Application Load Balancer (ALB) with HTTPS enabled. PostgreSQL runs on a separate EC2 instance, providing separation between the application and database layers.

The objective of this project is to gain practical experience in AWS infrastructure provisioning, application deployment, database integration, load balancing, HTTPS configuration and application health monitoring.

## 2. Architecture

### High-Level Architecture

<img width="558" height="434" alt="image" src="https://github.com/user-attachments/assets/413594ad-5a9a-4b9d-80a6-0efaeba71e72" />



### Architecture Components

1. **Amazon EC2 – Application Server**
   - Hosts the Spring Boot application.
   - Application deployed as an executable JAR.
   - Application runs on port 8080.

2. **Amazon EC2 – Database Server**
   - Hosts PostgreSQL database.
   - Maintains application data.
   - Spring Boot application connects to PostgreSQL using database configuration supplied through environment variables.

3. **Application Load Balancer (ALB)**
   - Receives incoming application requests.
   - HTTPS listener configured on port 443.
   - Forwards requests to the Spring Boot application through the target group.
   - Performs application health checks.

4. **HTTPS Configuration**
   - Configured HTTPS listener on ALB.
   - Used a locally generated self-signed certificate for testing.
   - ALB forwards requests to the application using HTTP on port 8080.

## 3. AWS Services and Technologies Used

| Technology / Service | Purpose |
|---|---|
| Amazon EC2 | Application and database hosting |
| Application Load Balancer | Application traffic distribution |
| AWS Security Groups | Network access control |
| HTTPS / SSL Certificate | Secure client-to-ALB connection |
| Java 17 | Application runtime |
| Spring Boot | Backend application development |
| PostgreSQL | Relational database |
| Maven | Dependency management and build |
| Spring Boot Actuator | Application health monitoring |
| Postman | API testing |
| Git & GitHub | Source code management |

## 4. Application Configuration

The Spring Boot application uses environment variables for database connectivity.

Example configuration:

```properties
spring.application.name=DummyApp

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

management.endpoints.web.exposure.include=health
```

Database credentials are supplied externally rather than hardcoded in the application configuration.

## 5. Deployment Steps

### Step 1: AWS Infrastructure Setup
- Created two Amazon EC2 instances.
- Configured one instance for the Spring Boot application.
- Configured another instance for PostgreSQL.
- Configured the required network access and security groups.

### Step 2: PostgreSQL Database Setup
- Installed and configured PostgreSQL on the database EC2 instance.
- Configured database connectivity.
- Established connectivity between the Spring Boot application and PostgreSQL.

### Step 3: Spring Boot Application Deployment
- Developed the Spring Boot application.
- Configured PostgreSQL connectivity using environment variables.
- Generated an executable JAR using Maven.
- Deployed the JAR file on the application EC2 instance.
- Started the application on port 8080.

### Step 4: Application Load Balancer Configuration
- Created an Application Load Balancer.
- Configured the target group to forward traffic to the application on port 8080.
- Configured the health check endpoint as `/actuator/health`.
- Verified that the application target became healthy.

### Step 5: HTTPS Configuration
- Configured an HTTPS listener on port 443.
- Generated and configured a local self-signed certificate.
- Verified HTTPS access through the ALB.

Note: The self-signed certificate is intended for learning and testing. A publicly trusted certificate should be used for production deployments.

## 6. Application Testing

The application was tested using Postman and the ALB endpoint.

### Health Check

Endpoint:

```text
/actuator/health
```

Purpose:
- Verify application availability.
- Validate the ALB target group health check.

### User API

Endpoint:

```text
/api/users
```

Purpose:
- Test the Spring Boot REST API.
- Verify application-to-database connectivity.
- Validate the API response through the Application Load Balancer.

Testing confirmed that the application could be accessed through the ALB and retrieve data from PostgreSQL.

## 7. Key Learnings

Through this project, I gained practical experience in:

- Provisioning and configuring AWS EC2 instances.
- Deploying a Spring Boot application on AWS.
- Hosting PostgreSQL on a separate EC2 instance.
- Establishing application-to-database connectivity.
- Configuring Application Load Balancer and target groups.
- Configuring HTTPS listeners and SSL certificates.
- Implementing application health checks using Spring Boot Actuator.
- Managing application configuration using environment variables.
- Troubleshooting AWS infrastructure and application connectivity issues.

## 8. Future Enhancements

The following enhancements are planned to improve the architecture:

- Implement Multi-AZ architecture for high availability.
- Configure Auto Scaling for application instances.
- Introduce Amazon RDS PostgreSQL for managed database services.
- Configure Route 53 with a custom domain.
- Integrate AWS Certificate Manager for publicly trusted HTTPS certificates.
- Implement CI/CD using GitHub Actions.
- Introduce Docker-based application deployment.
- Explore Amazon EKS for container orchestration.
- Strengthen infrastructure security and monitoring.

## 9. Repository Structure

```text
aws-springboot-postgresql-deployment/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md
```

## 10. Conclusion

This project represents my practical hands-on experience in deploying a Spring Boot application on AWS using EC2, PostgreSQL, Application Load Balancer and HTTPS.

It demonstrates the implementation of a basic multi-tier cloud architecture and provides a foundation for exploring more advanced AWS architecture concepts, including high availability, scalability, security and automation.

**Author:** Indranil Goswami

**Project Type:** AWS Cloud Architecture & Application Deployment

**Repository:** https://github.com/rishigit007/aws-springboot-postgresql-deployment
