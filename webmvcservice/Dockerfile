FROM openjdk:25-ea-jdk AS build
WORKDIR /app
RUN curl -fsSL https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.tar.gz | tar -xzC /opt && \
        ln -s /opt/apache-maven-3.9.6/bin/mvn /usr/local/bin/mvn
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests
 
FROM openjdk:25-ea-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]

# Build the image
#docker build -t webmvcservice .

# Run the container
#docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=prod webmvcservice