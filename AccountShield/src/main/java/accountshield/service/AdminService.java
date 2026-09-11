package accountshield.service;

import accountshield.entity.Authority;
import accountshield.entity.User;
import accountshield.mapper.UserMapper;
import accountshield.model.response.UserResponse;
import accountshield.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;


    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    private User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new accountshield.exception.BusinessException(accountshield.exception.ExceptionConstants.USER_NOT_FOUND));
    }

    public UserResponse getUserResponseById(Long id) {
        return UserMapper.toResponse(getUserById(id));
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new accountshield.exception.BusinessException(accountshield.exception.ExceptionConstants.USER_NOT_FOUND);
        }
        userRepository.deleteById(id);
    }

    public UserResponse changeUserStatus(Long id, String newStatus) {
        User user = getUserById(id);
        user.setStatus(newStatus);
        return UserMapper.toResponse(userRepository.save(user));
    }

    public UserResponse makeAdmin(Long id) {
        User user = getUserById(id);
        
        boolean isAdmin = user.getAuthorities().stream()
                .anyMatch(auth -> "ROLE_ADMIN".equals(auth.getAuthority()));
                
        if (!isAdmin) {
            Authority adminAuth = Authority.builder()
                    .authority("ROLE_ADMIN")
                    .user(user)
                    .build();
            user.getAuthorities().add(adminAuth);
            user = userRepository.save(user);
        }
        return UserMapper.toResponse(user);
    }
}
