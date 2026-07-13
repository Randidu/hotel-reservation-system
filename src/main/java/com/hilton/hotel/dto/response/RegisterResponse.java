package com.hilton.hotel.dto.response;

import com.hilton.hotel.domain.Guest;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    private Long id;
    private String keyCloakID;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDateTime createdAt;

    // Factory method to convert from Guest entity
    public static RegisterResponse from(Guest guest) {
        return RegisterResponse.builder()
                .id(guest.getId())
                .keyCloakID(guest.getKeycloakID())
                .firstName(guest.getFirst_name())
                .lastName(guest.getLast_name())
                .email(guest.getEmail())
                .phone(guest.getPhone())
                .createdAt(guest.getCreatedAt())
                .build();
    }
}
