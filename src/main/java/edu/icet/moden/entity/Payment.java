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
public class Payment {
    @Id
    private String paymentId;
    private String paymentMethod;
    private String paymentDate;
    private Double amount;
}
