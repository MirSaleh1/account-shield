package accountshield.service;

import accountshield.entity.User;
import accountshield.mapper.UserMapper;
import accountshield.model.request.UpdateProfileRequest;
import accountshield.model.response.TokenResponse;
import accountshield.model.response.UserResponse;
import accountshield.repository.UserRepository;
import accountshield.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserResponse getMyProfile() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new accountshield.exception.BusinessException(accountshield.exception.ExceptionConstants.USER_NOT_FOUND));
        return UserMapper.toResponse(user);
    }

    public UserResponse updateMyProfile(UpdateProfileRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new accountshield.exception.BusinessException(accountshield.exception.ExceptionConstants.USER_NOT_FOUND));

        if (request.name() != null && !request.name().isEmpty()) {
            user.setName(request.name());
        }

        if (request.password() != null && !request.password().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }

        User updatedUser = userRepository.save(user);

        return UserMapper.toResponse(updatedUser);
    }
}
