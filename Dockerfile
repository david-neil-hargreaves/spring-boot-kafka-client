FROM amazoncorretto:21.0.4-alpine3.18
# amazoncorretto is an implementation of the Open Java Development Kit (OpenJDK).
MAINTAINER beowulf.com
COPY target/spring-boot-kafka-client-0.0.1-SNAPSHOT.war spring-boot-kafka-client-0.0.1-SNAPSHOT.war
# Note that the application is packaged as a war rather than a jar as it has a webapp directory (for JSPs).
ENTRYPOINT ["java","-jar","/spring-boot-kafka-client-0.0.1-SNAPSHOT.war"]