# spring-boot-kafka-client

TODO
* Complete this README.md.
* Sonar Cube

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
The following are required:
* Java.  Version 21.0.6 or later.
* Maven.  Version 3.6.3 or later.
* Docker.  Version 20.10.5 or later.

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
|JaCoCo (Code Coverage)|http://localhost:63342/spring-boot-kafka-client/spring_boot_kafka_client/target/site/jacoco/index.html|
|Checkstyle (Code standards Check)|http://localhost:63342/spring-boot-kafka-client/spring_boot_kafka_client/target/site/checkstyle.html|

### Running the Tests

### Unit Tests
The unit tests are executed automatically when the application is built.

They can also be executed independently:
* mvn test 

### Coding style tests
TODO
Checkstyle is used to check that the code adheres to a given set of coding standards.  These are configured in the pom.xml file (in the top-level directory).  The Checkstyle configuration used is that used by Google (google_checks.xml), with certain deviations as defined in the checkstyle-suppressions.xml file.

Checkstyle is run automatically when the application is built.

The target directory contains these Checkstyle files when the build completes:
|File|Contents|
|---|---|
|checkstyle-checker.xml|The Checkstyle configuration used (i.e. currently google_checks.xml).|
|checkstyle-suppressions.xml|Deviations from the Checkstyle configuration.| 
|checkstyle-result.xml|Checkstyle execution results.|

Checkstyle can also be executed independently.  To do this navigate to the top-level project directory (i.e. the one containing this README.md file) and then issue the following command:
* mvn checkstyle:checkstyle

### Test coverage checks
TODO
Jacoco is used to check that the code is sufficiently covered by unit tests.

Jacoco is run automatically when the application is built.

This has created target/site/jacoco/index.html.  Open this in a Web browser to view the Jacoco reports.

Jacoco can also be run independently after building the application:
* mvn jacoco:report

### Configuration
TODO
Source configuration files are stored in src/main/resources.

In the built application these can be found in target/classes.

There are two configuration files:

| File            | Contents                                                                                                                                                                                                                                                                                                                                                       |
|-----------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| log4j2.xml      | This configures logging for the application using the Log4j2 framework (note that this is substantially different from Log4j version 1). Logging can be configured to a file, the console, e-mail, database.  For details on how to configure Log4j2 for logging see [logging.apache.org]( https://logging.apache.org/log4j/2.x/manual/configuration.html).    |
| application.yml | This configures certain application details in 'key-value' format.                                                                                                                                                                                                                                                                                             |

### Properties
| Property | Possible Values |
|----------|-----------------|
TODO Complete

## Running the Application
TODO Debug mode!
To run the application:
java -Xdebug -Xrunjdwp:server=y,transport=dt_socket,address=8000,suspend=n -jar target\cake-manager-exec.jar

To use the user interface:
* Navigate in a Web browser to http://localhost:8080/

To test the endpoints via Swagger (basic user interface):
TODO Swagger
* Navigate in a Web browser to http://localhost:8080/swagger-ui/

## I.D.E. Settings
TODO
If developing the application in an IDE (integrated development environment) then some settings are advisory.

The exact settings will vary by IDE.  These are applicable to Eclipse:

| Item                                                            | Setting                                                                                                                                                                                                                                 |
|-----------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Preferences --> Java --> Code Style --> Formatter               | Import the eclipse-java-google-style.xml file supplied in the project.  This uses Google coding standards so that when the Format button is used code will be formatted in alignment with the Checkstyle configuration for the project. |
| Preferences --> Java --> Code Style --> Organize Imports        | Remove any explicit ordering of packages.  This will then sort the imports alphabetically, matching the order used by the Checkstyle configuration.                                                                                     |
| Preferences --> Java --> Compiler --> Compiler compliance level | 1.8                                                                                                                                                                                                                                     |
| Preferences --> Java --> Installed JREs                         | Ensure that the JRE 1.8 is added and checked as the default.                                                                                                                                                                            |

### Installing Lombok in Eclipse
TODO
Lombok is a framework used to reduce boilerplate code with respect to getters, setters, constructors etc.

It should be installed in Eclipse so that the IDE can recognise getters, setters etc. even when they are not explicitly defined in the code.

In order to do this from the command line execute the following command to displays the Maven repository directory for the current user:
* mvn help:evaluate -Dexpression=settings.localRepository -q -DforceStdout

Now navigate (cd) into that directory.

From there navigate into the directory holding the Lombok jar in use by the project i.e. currently org/projectlombok/lombok/1.18.12.

Now execute the following command:

* java -jar lombok-1.18.12.jar

This brings up a dialogue box.  It may detect the Eclipse installation automatically, or you may have to browse to find the eclipse.exe (or other executable).  Click the 'Install'/'Update' button.

To check that Lombok was successfully installed restart Eclipse and select Help and then About Eclipse IDE.

Something like the following will be shown in the text:
* Lombok v1.18.12 "Envious Ferret" is installed. https://projectlombok.org/

### Installing Lombok in Other IDEs
TODO
Lombok can be installed in other IDEs.  However, the installation process varies by IDE.

## Further Development
TODO
* Checkstyle fixes. 
* Productionising of the system e.g. configuration of the host, port etc.
* Testing in multiple devices.
* Performance testing and tuning.
* Authentication via OAuth2.
* Continuous Integration via any Cloud C.I. system.
* Containerisation.  w.i.p. Dockerfile

* Complete the user interface re adding a cake, exception handling.

## Built With
[Maven](https://maven.apache.org/) - Dependency Management

## Authors
David Hargreaves