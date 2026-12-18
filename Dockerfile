
#JDK 21
FROM eclipse-temurin:21-jdk

#/app its the foulder path
WORKDIR /app

#copy the file
COPY . .

#CMD prompts to install the project dependences
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

#determines the port of the project
EXPOSE 8080

#CMD prompts
CMD ["java", "-jar", "/app/target/boletoApi.jar"]