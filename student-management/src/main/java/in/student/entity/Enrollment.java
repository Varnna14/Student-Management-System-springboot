package in.student.entity;

import java.time.Instant;
import java.time.LocalDate;

import in.student.enums.EnrollmentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity

@Table(name="enrollments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY,optional = true)
	@JoinColumn(name="student_id",nullable=false)
	private Student student;
	@ManyToOne(fetch=FetchType.LAZY)
	private Course course;
	@Column(name="enrollment_status",nullable=false)
	private LocalDate enrollmentDate;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 15)
	private EnrollmentStatus status;
	@Column(name="created_at",nullable=false,updatable=false)
	private Instant createdAt;
	@Column(name="updated_at",nullable=false,updatable=false)
	private Instant updatedAt;
	
	@PrePersist
	protected void onCreate() {
		Instant now=Instant.now();
		createdAt=now;
		updatedAt=now;
	}

}
