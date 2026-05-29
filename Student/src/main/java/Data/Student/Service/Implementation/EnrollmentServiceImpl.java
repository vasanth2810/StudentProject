package Data.Student.Service.Implementation;

import Data.Student.DTO.EnrollmentDto;
import Data.Student.DTO.EnrollmentRequestDTO;
import Data.Student.Model.Batch;
import Data.Student.Model.Course;
import Data.Student.Model.Enrollment;
import Data.Student.Model.Student;
import Data.Student.Repository.BatchRepo;
import Data.Student.Repository.CourseRepo;
import Data.Student.Repository.EnrollmentRepo;
import Data.Student.Repository.StudentRepo;
import Data.Student.Service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired private EnrollmentRepo enrollmentRepo;
    @Autowired private StudentRepo studentRepo;
    @Autowired private CourseRepo courseRepo;
    @Autowired private BatchRepo batchRepo;

    @Override
    public EnrollmentDto enroll(EnrollmentRequestDTO dto) {
        if (enrollmentRepo.existsByStudentIdAndCourseIdAndBatchId(dto.getStudentId(), dto.getCourseId(), dto.getBatchId()))
            throw new RuntimeException("Student is already enrolled in this course and batch");

        Student student = studentRepo.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepo.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));
        Batch batch = batchRepo.findById(dto.getBatchId())
                .orElseThrow(() -> new RuntimeException("Batch not found"));

        Enrollment e = new Enrollment();
        e.setStudent(student);
        e.setCourse(course);
        e.setBatch(batch);
        e.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");

        return mapToDto(enrollmentRepo.save(e));
    }

    @Override
    public List<EnrollmentDto> getAll() {
        return enrollmentRepo.findAll().stream().map(this::mapToDto).toList();
    }

    @Override
    public List<EnrollmentDto> getByStudent(Integer studentId) {
        return enrollmentRepo.findByStudentId(studentId).stream().map(this::mapToDto).toList();
    }

    @Override
    public List<EnrollmentDto> getByCourse(Integer courseId) {
        return enrollmentRepo.findByCourseId(courseId).stream().map(this::mapToDto).toList();
    }

    @Override
    public List<EnrollmentDto> getByBatch(Long batchId) {
        return enrollmentRepo.findByBatchId(batchId).stream().map(this::mapToDto).toList();
    }

    @Override
    public void delete(Long id) {
        enrollmentRepo.deleteById(id);
    }

    private EnrollmentDto mapToDto(Enrollment e) {
        EnrollmentDto dto = new EnrollmentDto();
        dto.setId(e.getId());

        dto.setStudentId(e.getStudent().getId());
        dto.setStudentCode(e.getStudent().getStudentCode());
        dto.setStudentName(e.getStudent().getName());
        dto.setStudentEmail(e.getStudent().getEmail());

        dto.setCourseId(e.getCourse().getId());
        dto.setCourseName(e.getCourse().getCoursename());
        dto.setDepartment(e.getCourse().getDepartment());
        dto.setFees(e.getCourse().getFees());

        dto.setBatchId(e.getBatch().getId());
        dto.setBatchCode(e.getBatch().getBatchCode());
        dto.setBatchName(e.getBatch().getBatchName());
        dto.setStartDate(e.getBatch().getStartDate());
        dto.setEndDate(e.getBatch().getEndDate());
        dto.setDuration(e.getCourse().getDuration());

        dto.setEnrolledDate(e.getEnrolledDate());
        dto.setStatus(e.getStatus());
        return dto;
    }
}
