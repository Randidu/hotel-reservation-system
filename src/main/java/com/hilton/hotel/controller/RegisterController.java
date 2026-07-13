package com.hilton.hotel.controller;

import com.hilton.hotel.domain.Guest;
import com.hilton.hotel.dto.request.RegisterRequest;
import com.hilton.hotel.dto.response.RegisterResponse;
import com.hilton.hotel.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/register")
@RequiredArgsConstructor
public class RegisterController {

    private final RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<RegisterResponse> registerGuest(@Valid @RequestBody RegisterRequest request) {
        // Call service to register guest
        Guest guest = registrationService.register(request);

        // Map entity to response DTO
        RegisterResponse response = RegisterResponse.from(guest);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public ResponseEntity<List<RegisterResponse>> getAllGuests() {
        List<Guest> guests = registrationService.getAllGuests();
        List<RegisterResponse> responses = guests.stream()
                .map(RegisterResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}
