package edu.icet.moden.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentDTO {
    private String paymentId;
    private String paymentMethod;
    private String paymentDate;
    private Double amount;
}
