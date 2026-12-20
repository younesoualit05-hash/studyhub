FROM eclipse-temurin:17-jdk AS build

WORKDIR /projekt

COPY . .

RUN chmod +x gradlew

RUN ./gradlew --no-daemon :app:bootJar

RUN cp app/build/libs/*.jar /studyhub.jar


FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /studyhub.jar studyhub.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "studyhub.jar"]