package edu.icet.moden.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class Booking {
    @Id
    private String bookingId;
    private String startDate;
    private String endDate;
    private Double totalPrice;
    private Boolean withDriver;
    private String bookingStatus;
}
