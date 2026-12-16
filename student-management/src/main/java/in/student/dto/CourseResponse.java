package in.student.dto;

import java.time.Instant;

public record CourseResponse(
		Long id,
		String courseName,
		String courseCode,
		String description,
		Integer durationInMonths,
		Double fees,
		Integer maxStudents,
		String status,
		Instant createdAt,
		Instant updatedAt
		) {

}
