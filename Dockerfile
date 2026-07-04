FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY bin/ ./bin
COPY lib/ ./lib
EXPOSE 8080
CMD ["java", "-cp", "bin:lib/*", "main.Main"]
