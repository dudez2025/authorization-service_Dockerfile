# Используем легкий образ с OpenJDK 8 на базе Alpine Linux
FROM openjdk:8-jdk-alpine

# Устанавливаем рабочую директорию внутри контейнера
WORKDIR /app

# Копируем собранный JAR файл в контейнер
# Для Maven:
ADD target/authorization-service-1.0.0.jar app.jar
# Для Gradle (раскомментировать при необходимости):
# ADD build/libs/authorization-service-1.0.0.jar app.jar

# Открываем порт, на котором работает приложение
EXPOSE 8080

# Команда для запуска приложения
ENTRYPOINT ["java", "-jar", "app.jar"]