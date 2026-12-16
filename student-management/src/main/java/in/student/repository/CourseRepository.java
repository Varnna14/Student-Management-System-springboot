package in.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.student.entity.Course;

public interface CourseRepository extends JpaRepository<Course,Long>{

}
