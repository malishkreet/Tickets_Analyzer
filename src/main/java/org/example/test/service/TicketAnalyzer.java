package org.example.test.service;

import lombok.AllArgsConstructor;
import org.example.test.model.Ticket;
import org.example.test.util.DateUtils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
public class TicketAnalyzer {
    private final List<Ticket> tickets;

    public List<Ticket> filter(String origin, String destination) {
        return tickets.stream()
                .filter(t -> t.getOriginName().equals(origin)
                        && t.getDestinationName().equals(destination))
                .toList();
    }

    public Map<String, Long> minFlightTimeByCarrier (List<Ticket> filter) {
        Map<String, Long> result = new HashMap<>();

        for (Ticket t : filter) {
            LocalDateTime dep = DateUtils.parseDateTime(t.getDepartureDate(), t.getDepartureTime());
            LocalDateTime arr = DateUtils.parseDateTime(t.getArrivalDate(), t.getArrivalTime());
            long minutes = Duration.between(dep, arr).toMinutes();

            result.merge(t.getCarrier(), minutes, Math::min);
        }
        return result;
    }


    public double averagePrice(List<Ticket> filter) {
        return filter.stream().mapToInt(Ticket::getPrice).average().orElse(0);
    }

    // медиана
    public double medianPrice(List<Ticket> filter) {
        List<Integer> price = filter.stream()
                .map(Ticket::getPrice)
                .sorted()
                .toList();
        int n = price.size();
        if (n == 0) return 0;
        if (n % 2 == 1) return price.get(n / 2);
        return (price.get(n / 2 - 1) + price.get(n / 2)) / 2.0;
    }


}
