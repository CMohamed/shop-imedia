# iMedia24 Coding challenge

### Reference Documentation
For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Official Kotlin documentation](https://kotlinlang.org/docs/home.html)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/docs/2.4.3/gradle-plugin/reference/html/)
* [Create an OCI image](https://docs.spring.io/spring-boot/docs/2.4.3/gradle-plugin/reference/html/#build-image)
* [Flyway database migration tool](https://flywaydb.org/documentation/)

### Additional Links
These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

## Run locally
- Build: `./gradlew clean build`
- Run: `./gradlew bootRun`

## Swagger
Swagger UI is available at `http://localhost:8080/swagger-ui/index.html` once the app is running.

## Docker
- Build image: `docker build -t imedia24-shop .`
- Run container: `docker run -p 8080:8080 imedia24-shop`
