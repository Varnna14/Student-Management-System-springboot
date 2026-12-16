package in.student.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CourseRequest(
		@NotBlank(message="Course name is required")
		@Size(max=100,message="Course name must not exceed 100 characters")
		String courseName,
		@NotBlank(message="Course code is required")
		@Size(max=20,message="Course code must not exceed 20 characters")
		String courseCode,
		@Size(max=500,message="Description must not exceed 500 characters")
		String description,
		@NotBlank(message="Duration is required")
		@Positive(message="Duration must be greater")
		Integer durationInMonths,
		@NotBlank(message="Fees is required")
		@PositiveOrZero(message="Fees cannot be negetive")
		Double fees,
		@NotNull(message="Maximum students is required")
		@Positive(message="Maximum students musts be greater than zero")
		Integer maxStudents
		) {

}
