package accountshield.controller;

import accountshield.model.request.UpdateProfileRequest;
import accountshield.model.response.TokenResponse;
import accountshield.model.response.UserResponse;
import accountshield.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public UserResponse getMyProfile() {
        return userService.getMyProfile();
    }

    @PutMapping("/profile")
    public UserResponse updateMyProfile(@RequestBody UpdateProfileRequest request) {
        return userService.updateMyProfile(request);
    }
}

