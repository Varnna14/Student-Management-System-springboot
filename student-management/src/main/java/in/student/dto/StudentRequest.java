package in.student.dto;

import java.time.LocalDate;

import in.student.entity.Address;
import in.student.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StudentRequest (
	@NotBlank(message="First name is required")
	@Size(max=50,min=2,message="First name cannot exceed 50 characters and must not be less than 2 characters")
	String firstName,
	@Size(max=50,message="Last name cannot exceed 50 characters")
	String lastName,
	@NotBlank(message="Email is required")
	@Email(message="Enter a valid Email address")
	String email,
	@NotBlank(message="Phone is required")
	@Pattern(regexp="^[0-9]{10}$",message="Enter a valid phone number")
	String phone,
	@NotNull(message = "Age is required")
    Integer age,
    @NotNull(message = "Date of birth is required")
	@Past(message = "Date of birth must be in the past")
	LocalDate dob,
	@NotNull(message = "Gender is required")
	Gender gender,
	@NotNull(message = "Address is required")
	Address address
) {}
