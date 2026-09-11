package accountshield.mapper;

import accountshield.entity.User;
import accountshield.model.response.UserResponse;

import java.util.List;

public interface UserMapper {
    static UserResponse toResponse(User user) {
        if (user == null) {
            throw new accountshield.exception.BusinessException(accountshield.exception.ExceptionConstants.USER_CANNOT_BE_NULL);
        }

        return new UserResponse(
                user.getName(),
                user.getEmail()
        );
    }
}
