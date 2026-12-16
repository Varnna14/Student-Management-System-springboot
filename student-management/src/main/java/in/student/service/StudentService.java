package in.student.service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import in.student.dto.StudentRequest;
import in.student.dto.StudentResponse;
import in.student.entity.Student;
import in.student.exception.DuplicateEmailException;
import in.student.exception.StudentNotFoundException;
import in.student.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    // Constructor injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    //create student
    public StudentResponse createStudent(StudentRequest request) {
        if (studentRepository.existsByEmail(request.email().trim())) {
            throw new DuplicateEmailException(
                "Student already exists with email: " + request.email()
            );
        }
        Student student = new Student();
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email().trim());
        student.setGender(request.gender());
        student.setDob(request.dob());
        student.setAddress(request.address());
        student.setPhone(request.phone());
        student.setAge(request.age());

        Student savedStudent = studentRepository.save(student);
        return mapToResponse(savedStudent);
    }
    //get students all with pagination
    public List<StudentResponse> getAllStudents(int page, int size) {
        Page<Student> pageResponse =
            studentRepository.findAll(PageRequest.of(page, size));
        List<StudentResponse> response = new ArrayList<>();
        for (Student student : pageResponse.getContent()) {
            response.add(mapToResponse(student));
        }
        return response;
    }
    // get student by id
    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException(
                    "Student not found with ID: " + id
                )
            );
        return mapToResponse(student);
    }
    // update student
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException(
                    "Student not found with ID: " + id
                )
            );
        // Check duplicate email excluding current student
        if (studentRepository.existsByEmailAndIdNot(
                request.email().trim(), id)) {
            throw new DuplicateEmailException(
                "Email already belongs to another student: "
                + request.email()
            );
        }
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email().trim());
        student.setPhone(request.phone());
        student.setAge(request.age());
        student.setGender(request.gender());
        student.setDob(request.dob());
        student.setAddress(request.address());
        Student updatedStudent = studentRepository.save(student);
        return mapToResponse(updatedStudent);
    }
    // delete student
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() ->
                new StudentNotFoundException(
                    "Student not found with ID: " + id
                )
            );
        studentRepository.delete(student);
    }
    // search student by name
    public List<StudentResponse> searchStudents(String name) {
        List<Student> students =
            studentRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                    name, name
                );
        List<StudentResponse> response = new ArrayList<>();
        for (Student student : students) {
            response.add(mapToResponse(student));
        }
        return response;
    }

    // dto mappings
    private StudentResponse mapToResponse(Student student) {

        return new StudentResponse(
            student.getId(),
            student.getFirstName(),
            student.getLastName(),
            student.getEmail(),
            student.getPhone(),
            student.getAge(),
            student.getGender(),
            student.getDob(),
            student.getAddress(),
            student.getCreatedAt(),
            student.getUpdatedAt()
        );
    }
}