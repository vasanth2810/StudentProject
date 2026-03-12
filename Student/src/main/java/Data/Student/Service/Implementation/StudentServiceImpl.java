package Data.Student.Service.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Data.Student.DTO.StudentDto;
import Data.Student.DTO.StudentRequestDTO;
import Data.Student.Model.Student;
import Data.Student.Repository.StudentRepo;
import Data.Student.Service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private  StudentRepo repo;

    @Override
    public List<StudentDto> listAll() {
        List<Student> s=repo.findAll();
        return s.stream().map(this::mapToDto).toList();
    }

    @Override
    public StudentDto save(StudentRequestDTO dto) {
        Student s=new Student();
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setCourse(dto.getCourse());
        s.setAge(dto.getAge());
        Student saved=repo.save(s);

        return mapToDto(saved);
    }

    @Override
    public StudentDto update(Integer id, StudentRequestDTO dto) {
        Student s= repo.findById(id).orElseThrow(()->new RuntimeException("Student Not Found"));
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setCourse(dto.getCourse());
        s.setAge(dto.getAge());
        Student updated=repo.save(s);

        return mapToDto(updated);
        
    }

    @Override
    public StudentDto get(Integer id) {
        Student s= repo.findById(id).orElse(null);
        return mapToDto(s);
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    // private StudentDto mapToDto(Student student){
    //     StudentDto dto=new StudentDto();
    //     dto.setName(student.getName());
    //     dto.setCourse(student.getCourse());
    //     dto.setEmail(student.getEmail());
    //     dto.setAge(student.getAge());
    //     return dto;
    // }

    @Override
    public void softDelete(Integer id){
        Student student = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student.setDeleted(true);
        repo.save(student);
    }

    public List<StudentDto> listAll1() {
        List<Student> s=repo.findByDeletedFalse();
        return s.stream().map(this::mapToDto).toList();
    }

    private StudentDto mapToDto(Student student){

        if(student == null){
            return null;
        }
        StudentDto dto=new StudentDto();
        dto.setName(student.getName());
        dto.setCourse(student.getCourse());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        return dto;

    }

    @Override
    public void softDelete(Integer id){
        Student student = repo.findById(id).orElseThrow(() -> new RuntimeException("student not found"));
        student.setDeleted(true);
        repo.save(student);

    }

    public List<StudentDto> findDeleteByFalse(){
        List<Student> s=repo.findByDeletedFalse();
        return s.stream().map(this::mapToDto).toList();
    }
}