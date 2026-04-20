package Data.Student.Service;

import Data.Student.DTO.UserRequestDTO;
import Data.Student.DTO.UserResponseDTO;

import java.util.List;

public interface UserService {

    List<UserResponseDTO> listAll();

    List<UserResponseDTO> listActiveUsers();

    UserResponseDTO get(Integer id);

    UserResponseDTO save(UserRequestDTO dto);

    UserResponseDTO update(Integer id, UserRequestDTO dto);

    void delete(Integer id);

    void softDelete(Integer id);
}