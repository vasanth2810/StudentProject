package Data.Student.Service.Implementation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import Data.Student.DTO.InstructorRequestDTO;
import Data.Student.DTO.InstructorResponseDTO;
import Data.Student.Model.Instructor;
import Data.Student.Repository.InstructorRepo;
import Data.Student.Service.InstructorService;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepo repo;

    @Override
    public List<InstructorResponseDTO> listAll() {
        return repo.findByDeletedFalse().stream().map(this::mapToDto).toList();
    }

    // @Override
    // public Page<InstructorResponseDTO> listAll(String search, int page, int size) {
    //     PageRequest pageable = PageRequest.of(page, size);
    //     if (search != null && !search.isEmpty()) {
    //         return repo.searchAllColumns(search, pageable).map(this::mapToDto);
    //     }
    //     return repo.findByDeletedFalse(pageable).map(this::mapToDto);
    // }

//     @Override
// public Page<InstructorResponseDTO> filterInstructors(
//         String search, String city, String state, Boolean active, int page, int size) {

//     PageRequest pageable = PageRequest.of(page, size);
// //FILTER
//     // handle empty values
//     search = (search == null || search.isBlank()) ? null : search;
//     city = (city == null || city.isBlank()) ? null : city;
//     state = (state == null || state.isBlank()) ? null : state;

//     return repo.filterAndSearch(search, city, state, active, pageable)
//             .map(this::mapToDto);
// }

@Override
public Page<InstructorResponseDTO> getInstructors(
        String search, String city, String state, Boolean active,
        int page, int size, String sortBy, String direction) {

    //handle empty values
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
    public InstructorResponseDTO get(Integer id) {
        return mapToDto(repo.findById(id).orElse(null));
    }

    @Override
    public InstructorResponseDTO save(InstructorRequestDTO dto) {
        if (repo.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists: " + dto.getEmail());
        }
        Instructor i = new Instructor();
        i.setInstructorCode(generateInstructorCode());
        i.setName(dto.getName());
        i.setEmail(dto.getEmail());
        i.setBirthDate(dto.getBirthDate());
        i.setAddress(dto.getAddress());
        i.setCity(dto.getCity());
        i.setState(dto.getState());
        i.setCountry(dto.getCountry());
        i.setActive(true);
        i.setDeleted(false);
        return mapToDto(repo.save(i));
    }

    @Override
    public InstructorResponseDTO update(Integer id, InstructorRequestDTO dto) {
        Instructor i = repo.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
        i.setName(dto.getName());
        i.setEmail(dto.getEmail());
        i.setBirthDate(dto.getBirthDate());
        i.setAddress(dto.getAddress());
        i.setCity(dto.getCity());
        i.setState(dto.getState());
        i.setCountry(dto.getCountry());
        return mapToDto(repo.save(i));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public void softDelete(Integer id) {
        Instructor i = repo.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
        i.setDeleted(true);
        i.setActive(false);
        repo.save(i);
    }

    @Override
    public void activate(Integer id) {
        Instructor i = repo.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
        i.setActive(true);
        repo.save(i);
    }

    @Override
    public void deactivate(Integer id) {
        Instructor i = repo.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
        i.setActive(false);
        repo.save(i);
    }

    private String generateInstructorCode() {
        String prefix = "INS" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        Instructor last = repo.findTopByOrderByIdDesc().orElse(null);
        int nextNumber = 1;
        if (last != null && last.getInstructorCode() != null && last.getInstructorCode().startsWith(prefix)) {
            try {
                nextNumber = Integer.parseInt(last.getInstructorCode().substring(prefix.length())) + 1;
            } catch (NumberFormatException e) {
                nextNumber = 1;
            }
        }
        return prefix + String.format("%04d", nextNumber);
    }

    private InstructorResponseDTO mapToDto(Instructor i) {
        if (i == null) return null;
        InstructorResponseDTO dto = new InstructorResponseDTO();
        dto.setId(i.getId());
        dto.setInstructorCode(i.getInstructorCode());
        dto.setName(i.getName());
        dto.setEmail(i.getEmail());
        dto.setBirthDate(i.getBirthDate());
        dto.setAge(i.getAge());
        dto.setAddress(i.getAddress());
        dto.setCity(i.getCity());
        dto.setState(i.getState());
        dto.setCountry(i.getCountry());
        dto.setActive(i.isActive());
        dto.setDeleted(i.isDeleted());
        return dto;
    }
}
