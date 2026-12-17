# Perform extraction in seperate builder container
FROM bellsoft/liberica-openjdk-debian:25 AS builder 
WORKDIR /builder

COPY mvnw ./mvnw
COPY .mvn/ ./.mvn/
COPY pom.xml ./pom.xml

RUN ./mvnw dependency:go-offline

COPY src/ ./src

RUN ./mvnw package -DskipTests

# Perform extraction in seperate builder container
FROM bellsoft/liberica-openjre-debian:25 AS extractor
WORKDIR /extractor


# Copy jar file to work dir and rename
COPY --from=builder builder/target/*.jar application.jar

# Extract jar file using efficient layout
RUN java -Djarmode=tools -jar application.jar extract --layers --destination extracted

# Runtime container
FROM bellsoft/liberica-openjre-debian:25
WORKDIR /application

RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring

# Copy extracted jar contents from builder container into runtime the container
COPY --from=extractor /extractor/extracted/dependencies/ ./
COPY --from=extractor /extractor/extracted/spring-boot-loader/ ./
COPY --from=extractor /extractor/extracted/snapshot-dependencies/ ./
COPY --from=extractor /extractor/extracted/application/ ./

# Start application jar
ENTRYPOINT ["java", "-jar", "application.jar"]