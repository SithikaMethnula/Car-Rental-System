package edu.icet.moden.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserDTO {
    private String userId;
    private String userName;
    private String password;
    private String email;
    private String role;
}
