package org.example.test;

import org.example.test.model.Ticket;
import org.example.test.service.TicketAnalyzer;
import org.example.test.service.TicketLoader;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("--------------------------------");
            System.out.println("Usage: java -jar target/tickets-analyzer-jar-with-dependencies.jar tickets.json");
            System.out.println("--------------------------------");
            return;
        }

        String filePath = args[0];

        TicketLoader loader = new TicketLoader();
        List<Ticket> tickets = loader.load(filePath);

        TicketAnalyzer analyzer = new TicketAnalyzer(tickets);
        List<Ticket> filtered = analyzer.filter("Владивосток", "Тель-Авив");

        // Минимальное время
        System.out.println("Минимальное время полета Владивосток - Тель-Авив:");
        Map<String, Long> minTimes = analyzer.minFlightTimeByCarrier(filtered);
        for (var entry : minTimes.entrySet()) {
            long mins = entry.getValue();
            System.out.printf("%s: %dч %dм%n", entry.getKey(), mins / 60, mins % 60);
        }

        // Среднее,медиана
        double avg = analyzer.averagePrice(filtered);
        double median = analyzer.medianPrice(filtered);
        System.out.println();
        System.out.printf("Средняя цена: %.2f%n", avg);
        System.out.printf("Медиана: %.2f%n", median);
        System.out.printf("Разница: %.2f%n", avg - median);
    }
}