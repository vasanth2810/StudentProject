package Data.Student.Service.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import Data.Student.DTO.StudentDto;
import Data.Student.DTO.StudentRequestDTO;
import Data.Student.Model.Student;
import Data.Student.Repository.StudentRepo;
import Data.Student.Service.StudentService;
import org.springframework.data.domain.Sort;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo repo;

    @Override
    public List<StudentDto> listAll() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }
// PAGINATION
    // @Override
    // public Page<StudentDto> listAll(int page, int size) {
    //     return repo.findByDeletedFalse(PageRequest.of(page, size)).map(this::mapToDto);
    // }
    // @Override
    // public Page<StudentDto> listAll(String search, int page, int size) {
    //     PageRequest pageable = PageRequest.of(page, size);
    //     if (search != null && !search.isEmpty()) {
    //         return repo.searchAllColumns(search, pageable).map(this::mapToDto);
    //     }
    //     return repo.findByDeletedFalse(pageable).map(this::mapToDto);
    // }
//FILTER
// @Override
// public Page<StudentDto> filterStudents(String search, String city, String state, Boolean active, int page, int size) {

//     Pageable pageable = PageRequest.of(page, size);

//     return repo.filterAndSearch(search, city, state, active, pageable)
//             .map(this::mapToDto);
// }

@Override
public Page<StudentDto> getStudents(
        String search, String city, String state, Boolean active,
        int page, int size, String sortBy, String direction) {

    //handle null/empty
    search = (search == null || search.isBlank()) ? null : search;
    city = (city == null || city.isBlank()) ? null : city;
    state = (state == null || state.isBlank()) ? null : state;

    //sorting logic
    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.filterAndSearch(search, city, state, active, pageable)
            .map(this::mapToDto);
}

    @Override
    public StudentDto save(StudentRequestDTO dto) {
        Student s = new Student();
        s.setStudentCode(generateStudentCode());
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setBirthDate(dto.getBirthDate());
        s.setAddress(dto.getAddress());
        s.setCity(dto.getCity());
        s.setState(dto.getState());
        s.setCountry(dto.getCountry());
        s.setPincode(dto.getPincode());
        s.setActive(true);
        s.setDeleted(false);
        return mapToDto(repo.save(s));
    }

    @Override
    public StudentDto update(Integer id, StudentRequestDTO dto) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student Not Found"));
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setBirthDate(dto.getBirthDate());
        s.setAddress(dto.getAddress());
        s.setCity(dto.getCity());
        s.setState(dto.getState());
        s.setCountry(dto.getCountry());
        s.setPincode(dto.getPincode());
        return mapToDto(repo.save(s));
    }

    @Override
    public StudentDto get(Integer id) {
        return mapToDto(repo.findById(id).orElse(null));
    }

//     @Override
//     public StudentDto get(Integer id) {
//     Student s = repo.findById(id)
//         .filter(st -> !st.isDeleted())   //filter deleted
//         .orElseThrow(() -> new RuntimeException("Student not found"));

//     return mapToDto(s);
// }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public void softDelete(Integer id) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setDeleted(true);
        s.setActive(false);
        repo.save(s);
    }

    @Override
    public List<StudentDto> findDeletedByFalse() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }

    @Override
    public void activate(Integer id) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setActive(true);
        repo.save(s);
    }

    @Override
    public void deactivate(Integer id) {
        Student s = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setActive(false);
        repo.save(s);
    }

    // private String generateStudentCode() {
    //     String lastCode = repo.findLastStudentCode().orElse("STD0000");
    //     int lastNumber = 0;
    //     try {
    //         lastNumber = Integer.parseInt(lastCode.replaceAll("\\D", ""));
    //     } catch (NumberFormatException e) {
    //         lastNumber = 0;
    //     }
    //     return "STD" + String.format("%04d", lastNumber + 1);
    // }
    private String generateStudentCode() {

    Student lastStudent = repo.findTopByOrderByIdDesc().orElse(null);

    String lastCode = (lastStudent != null) ? lastStudent.getStudentCode() : "STD0000";

    int lastNumber = 0;

    try {
        lastNumber = Integer.parseInt(lastCode.replaceAll("\\D", ""));
    } catch (NumberFormatException e) {
        lastNumber = 0;
    }

    return "STD" + String.format("%04d", lastNumber + 1);
}

    private StudentDto mapToDto(Student student) {
        if (student == null) return null;
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setStudentCode(student.getStudentCode());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setBirthDate(student.getBirthDate());
        dto.setAge(student.getAge());
        dto.setAddress(student.getAddress());
        dto.setCity(student.getCity());
        dto.setState(student.getState());
        dto.setCountry(student.getCountry());
        dto.setPincode(student.getPincode());
        dto.setActive(student.isActive());
        dto.setDeleted(student.isDeleted());
        return dto;
    }
}
