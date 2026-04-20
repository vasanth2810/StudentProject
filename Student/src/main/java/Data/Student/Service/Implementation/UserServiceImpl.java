package Data.Student.Service.Implementation;

import Data.Student.DTO.UserRequestDTO;
import Data.Student.DTO.UserResponseDTO;
import Data.Student.Model.User;
import Data.Student.Repository.UserRepo;
import Data.Student.Service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Get All Users
    @Override
    public List<UserResponseDTO> listAll() {
        return repo.findByDeletedFalse()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // Get Only Active (non-deleted) Users
    @Override
    public List<UserResponseDTO> listActiveUsers() {
        return repo.findByDeletedFalse()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // Get User By ID
    @Override
    public UserResponseDTO get(Integer id) {
        User user = repo.findById(id).orElse(null);
        return mapToDto(user);
    }

    // Create New User
    @Override
    public UserResponseDTO save(UserRequestDTO dto) {
        String email = dto.getEmail().toLowerCase();
        if (repo.existsByEmail(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        return mapToDto(repo.save(user));
    }

    // Update User
    @Override
    public UserResponseDTO update(Integer id, UserRequestDTO dto) {
        User user = repo.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        String email = dto.getEmail().toLowerCase();
        if (!user.getEmail().equals(email) && repo.existsByEmail(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }

        user.setName(dto.getName());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        return mapToDto(repo.save(user));
    }

    // Hard Delete
    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    // Soft Delete
    @Override
    public void softDelete(Integer id) {
        User user = repo.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setDeleted(true);
        repo.save(user);
    }

    // Helper: Map Entity  DTO
    private UserResponseDTO mapToDto(User user) {
        if (user == null) return null;

        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
}