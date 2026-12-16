
package in.student.dto;

import java.time.Instant;
import java.time.LocalDate;

import in.student.entity.Address;
import in.student.enums.Gender;

public record StudentResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    String phone,
    Integer age,
    Gender gender,
    LocalDate dob,
    Address address,
    Instant createdAt,
    Instant updatedAt
) {

}

