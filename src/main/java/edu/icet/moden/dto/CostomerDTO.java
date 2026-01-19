package edu.icet.moden.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CostomerDTO {
    private String customerId;
    private String customerName;
    private String address;
    private String email;
    private String contactNo;
    private String nic;
}
