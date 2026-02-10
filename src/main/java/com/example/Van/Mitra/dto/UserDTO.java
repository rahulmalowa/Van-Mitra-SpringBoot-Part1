package com.example.Van.Mitra.dto;

// Controller → Service data pass karne ke liye

import com.example.Van.Mitra.entity.User;
import com.example.Van.Mitra.validation.SignupValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
public class UserDTO {

//    @NotBlank(message = "First name is required")
//    private String firstName;
//
//    private String lastName; // optional → null allowed
//
//    @NotBlank(message = "Phone number is required")
//    private String phone;
//
//    @NotBlank(message = "Email is required")
//    @Email(message = "Invalid email format")
//    private String emailId;
@NotBlank(
        message = "Name is required",
        groups = SignupValidation.class
)
private String name;



    @NotBlank(
            message = "Phone number is required",
            groups = SignupValidation.class
    )
    private String phone;

    @NotBlank(
            message = "Email is required",
            groups = SignupValidation.class
    )
    @Email(
            message = "Invalid email format",
            groups = SignupValidation.class
    )
    private String emailId;

}
