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
public class Car {
    @Id
    private String carId;
    private String brand;
    private Integer seatingCapacity;
    private String model;
    private String fuelType;
    private Double pricePerDay;
    private String status;
}
