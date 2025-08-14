# spring-boot-kafka-client

## Requirements
This application is a sample Spring Boot application which demonstrates:
* Kafka publishing and consuming.
* Database persistence (PostgreSQL).
* Java Server Pages (JSPs).

Static code checking is performed using:
* JaCoCo - measures code coverage i.e. which parts of the application code are covered by unit tests.
* Checkstyle - measures code against a set of suggested standards.

## Getting Started

### Prerequisites
Ensure that your environment has the following software installed.
| Item | Details | Download U.R.L. |
| ------------ | ------------- | ------------ |
| Java JDK | Java Platform Standard Edition Development Kit (JDK) version 21.0.6 upwards.  This is required for building the application, not for running it. | [www.oracle.com](https://www.oracle.com/java/technologies/javase-jdk8-downloads.html)       |
| Java JRE | Java Platform Standard Edition Runtime Environment (JRE) version 21.0.6 upwards.  This is required for running the application.  Note that a Java JDK installation includes a JRE. | [www.oracle.com](https://www.oracle.com/java/technologies/javase-jre8-downloads.html)       |
| Maven | Apache Maven version 3.6.3 upwards.  This is required for building the application. | [maven.apache.ord](https://maven.apache.org/download.cgi) |
| Docker | Docker Desktop version 20.10.5 upwards. | https://www.docker.com/ |

### Running the Application
To build and run the application:
* mvn clean install
* docker-compose up --build

### URLs
Once running the following can be accessed to test the application and monitor it.
|Item|URL|
|----|---|
|Example API|http://localhost:8081/api/cities|
|Example JSP View|http://localhost:8081/api/ciudades/view/all|
|PostgreSQL Database User Interface|http://localhost:8080/|
|Kafka Event Management User Interface|http://localhost:28080/|

### Unit Tests
The unit tests are executed automatically when the application is built.

They can also be executed independently:
* mvn test 

### Coding standards checks
Checkstyle is used to check that the code adheres to a given set of coding standards.  

Checkstyle violations do not cause the build to fail. 

To run Checkstyle - navigate to the top-level project directory (i.e. the one containing this README.md file) and then issue the following command:
* mvn checkstyle:checkstyle

The Checkstyle report is then available at:
http://localhost:63342/spring-boot-kafka-client/spring_boot_kafka_client/target/site/checkstyle.html

### Test coverage checks
JaCoCo is used to check that the code is sufficiently covered by unit tests.

JaCoCo is run automatically when the application is built.

Jacoco can also be run independently - navigate to the top-level project directory (i.e. the one containing this README.md file) and then issue the following command:
* mvn site:site

The JaCoCo report is then available at:
http://localhost:63342/spring-boot-kafka-client/spring_boot_kafka_client/target/site/jacoco/index.html

### Configuration
Source configuration files are stored in src/main/resources.

There is one configuration file:

| File                      | Contents                                                                                                                                                                                                                                                                                                                                                       |
|---------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| application.properties | This configures certain application details in 'key-value' format.                                                                                                                                                                                                                                                                                             |

## Debugging the Application
TODO

To test the endpoints via Swagger (basic user interface):
TODO Swagger
* Navigate in a Web browser to http://localhost:8080/swagger-ui/


## Built With
[Maven](https://maven.apache.org/) - Dependency Management

## Authors
David Hargreaves