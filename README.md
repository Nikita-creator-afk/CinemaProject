# Кинопрокат (CinemaProject)

Учебный проект на Java (Jakarta EE, Servlet + JSP) с пагинацией и серверной валидацией.

## Функционал
- Список сеансов с пагинацией (по 10 записей, кнопки «Назад / Вперёд»)
- Добавление сеанса с серверной валидацией полей (пустые поля, числа, дата в будущем, диапазон зала, цена)
- Хранение данных в памяти (`SessionDaoInMemory`) с возможностью лёгкой замены на Oracle через DAO

## Технологии
- Java 17
- Jakarta EE 10 (Servlet API 6.0, JSP, JSTL)
- Maven (WAR)
- Apache Tomcat 10.1
- HTML/CSS (собственные стили)

## Запуск
1. Собрать WAR: `mvn clean package`
2. Скопировать `target/cinema.war` в папку `webapps` Tomcat 10
3. Запустить Tomcat и открыть: `http://localhost:8080/cinema/sessions`
