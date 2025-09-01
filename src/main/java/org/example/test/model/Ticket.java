package org.example.test.model;


import lombok.Data;

@Data
public class Ticket {
    private String origin;
    private String originName;
    private String destination;
    private String destinationName;
    private String carrier;
    private String departureDate;
    private String departureTime;
    private String arrivalDate;
    private String arrivalTime;
    private Integer price;
    private Integer stops;
}
