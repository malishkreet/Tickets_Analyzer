# Tickets Analyzer

Программа читает `tickets.json` (обёртка `{ "tickets": [...] }`) и считает:
- минимальное время полёта Владивосток - Тель-Авив **по каждому перевозчику**;
- **разницу** между средней ценой и медианной по маршруту Владивосток - Тель-Авив.

## Стек
- Java 17+
- Maven 3.8+

## Сборка и запуск (Linux)
```bash
mvn -q -DskipTests clean package

java -jar target/tickets-analyzer-jar-with-dependencies.jar tickets.json
