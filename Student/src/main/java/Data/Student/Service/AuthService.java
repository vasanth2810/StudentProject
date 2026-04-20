package Data.Student.Service;

import Data.Student.DTO.LoginRequestDTO;
import Data.Student.DTO.UserRequestDTO;

import java.util.Map;

public interface AuthService {

    void register(UserRequestDTO dto);

    Map<String, String> login(LoginRequestDTO dto);
}
