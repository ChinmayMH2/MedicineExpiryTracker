FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/MedicineExpiryTracker-0.0.1-SNAPSHOT.jar app.jar
COPY medicines.csv medicines.csv

ENV MEDICINE_DATA_FILE=/app/data/medicines.csv

ENTRYPOINT ["java", "-cp", "app.jar", "com.medicine.Main"]