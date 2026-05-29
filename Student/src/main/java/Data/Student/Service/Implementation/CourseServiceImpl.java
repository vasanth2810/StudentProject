package Data.Student.Service.Implementation;

import Data.Student.DTO.CourseRequestDTO;
import Data.Student.DTO.CourseResponseDTO;
import Data.Student.Model.Course;
import Data.Student.Repository.CourseRepo;
import Data.Student.Service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepo repo;

    @Override
    public List<CourseResponseDTO> listAll() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }
// PAGINATION
    // @Override
    // public Page<CourseResponseDTO> listAll(int page, int size) {
    //     return repo.findByDeletedFalse(PageRequest.of(page, size)).map(this::mapToDto);
    // }
// SEARCHING
    // @Override
    // public Page<CourseResponseDTO> listAll(String search, int page, int size) {
    //     PageRequest pageable = PageRequest.of(page, size);
    //     if (search != null && !search.isEmpty()) {
    //         return repo.searchAllColumns(search, pageable).map(this::mapToDto);
    //     }
    //     return repo.findByDeletedFalse(pageable).map(this::mapToDto);
    // }
//FILTER
// @Override
// public Page<CourseResponseDTO> filterCourses(String search, String department, Boolean active, int page, int size) {

//     Pageable pageable = PageRequest.of(page, size);

//     //important (handle empty string)
//     search = (search == null || search.isBlank()) ? null : search;
//     department = (department == null || department.isBlank()) ? null : department;

//     return repo.filterAndSearch(search, department, active, pageable)
//             .map(this::mapToDto);
// }

@Override
public Page<CourseResponseDTO> getCourses(
        String search, String department, Boolean active,
        int page, int size, String sortBy, String direction) {

    //handle empty values
    search = (search == null || search.isBlank()) ? null : search;
    department = (department == null || department.isBlank()) ? null : department;

    //correct import (VERY IMPORTANT)
    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.filterAndSearch(search, department, active, pageable)
            .map(this::mapToDto);
}
    // Get Active Courses
    @Override
    public List<CourseResponseDTO> listActiveCourses() {
        return repo.findByActiveTrueAndDeletedFalse()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    //  Get Course By ID
    @Override
    public CourseResponseDTO get(Integer id) {
        return mapToDto(repo.findById(id).orElse(null));
    }

    // Create New Course
    @Override
    public CourseResponseDTO save(CourseRequestDTO dto) {
        if (repo.existsByCoursename(dto.getCoursename())) {
            throw new RuntimeException("Course already exists: " + dto.getCoursename());
        }
        Course c = new Course();
        c.setCoursename(dto.getCoursename());
        c.setDepartment(dto.getDepartment());
        c.setDuration(dto.getDuration());
        c.setFees(dto.getFees());
        c.setActive(true);
        c.setDeleted(false);
        return mapToDto(repo.save(c));
    }

    //Update Course
    @Override
    public CourseResponseDTO update(Integer id, CourseRequestDTO dto) {
        Course c = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
        c.setCoursename(dto.getCoursename());
        c.setDepartment(dto.getDepartment());
        c.setDuration(dto.getDuration());
        c.setFees(dto.getFees());
        return mapToDto(repo.save(c));
    }

    // Hard Delete
    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    //  Soft Delete
    @Override
    public void softDelete(Integer id) {
        Course c = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
        c.setDeleted(true);
        c.setActive(false);
        repo.save(c);
    }

    // Activate Course
    @Override
    public void activate(Integer id) {
        Course c = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
        c.setActive(true);
        repo.save(c);
    }

    // Deactivate Course
    @Override
    public void deactivate(Integer id) {
        Course c = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
        c.setActive(false);
        repo.save(c);
    }

    //  Map Entity  DTO
    private CourseResponseDTO mapToDto(Course c) {
        if (c == null) return null;
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setId(c.getId());
        dto.setCoursename(c.getCoursename());
        dto.setDepartment(c.getDepartment());
        dto.setDuration(c.getDuration());
        dto.setFees(c.getFees());
        dto.setActive(c.isActive());
        dto.setDeleted(c.isDeleted());
        return dto;
    }
}