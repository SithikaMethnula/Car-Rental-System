package edu.icet.moden.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BookingDTO {
    private String bookingId;
    private String startDate;
    private String endDate;
    private Double totalPrice;
    private Boolean withDriver;
    private String bookingStatus;
}
