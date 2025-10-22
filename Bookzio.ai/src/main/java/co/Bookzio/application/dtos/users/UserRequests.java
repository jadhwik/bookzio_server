package co.Bookzio.application.dtos.users;

import jakarta.validation.constraints.*;

public class UserRequests {

    public record UserCreateDto(
            @NotEmpty
            @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
            String name,

            @NotBlank(message = "Email is required")
            @Email(message = "Email must be valid")
            String email,

            @NotBlank(message = "Phone number is required")
            @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Invalid phone number format")
            String phoneNumber,

            @NotBlank(message = "Address is required")
            String address,

            @NotBlank(message = "City is required")
            String city,

            @NotBlank(message = "State is required")
            String state,

            @NotBlank(message = "Pincode is required")
            @Pattern(regexp = "^[0-9]{6}$", message = "Pincode must be 6 digits")
            String pincode,

            String initiatedById
    ) {
    }
}
