FROM eclipse-temurin:21-jre

ARG APP_VERSION

WORKDIR /app

COPY edge/build/libs/paycore-edge-${APP_VERSION}.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]