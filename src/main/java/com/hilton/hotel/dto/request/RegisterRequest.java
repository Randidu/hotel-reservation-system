package com.hilton.hotel.dto.request;


import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class RegisterRequest {

    @NotBlank(message = "first name is Required")
    @Size(min = 2,max = 50,message = "First name has to be between 2 - 50 characters")
    private String firstName;

    @NotBlank(message = "last name is Required")
    @Size(min = 2,max = 50,message = "Last name has to be between 2 - 50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

//    @Pattern(regexp = "^(\\(?\\d{3}\\)?[-. ]?\\d{3}[-. ]?\\d{4})$", message = "Phone number must be exactly 10 digits")
    private String phone;

//    @NotBlank(message = "Password is required")
//    @Size(min = 8 ,max = 100, message = "Password must be 8-100 characters")
    private String password;



}
