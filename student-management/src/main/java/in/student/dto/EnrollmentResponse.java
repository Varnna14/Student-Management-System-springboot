package in.student.dto;

import java.time.Instant;
import java.time.LocalDate;

import in.student.enums.EnrollmentStatus;

public record EnrollmentResponse(
		Long id,
		Long studentId,
		String studentName,
		String studentEmail,
		Long courseId,
		String courseName,
		String courseCode,
		LocalDate enrollmentDate,
		EnrollmentStatus status,
		Instant createdAt,
		Instant updatedAt
		
		) {

}
