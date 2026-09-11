package accountshield.controller;

import accountshield.model.response.UserResponse;
import accountshield.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public List<UserResponse> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        return adminService.getUserResponseById(id);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
    }

    @PutMapping("/users/{id}/status")
    public UserResponse changeUserStatus(@PathVariable Long id, @RequestParam String status) {
        return adminService.changeUserStatus(id, status);
    }

    @PutMapping("/users/{id}/make-admin")
    public UserResponse makeAdmin(@PathVariable Long id) {
        return adminService.makeAdmin(id);
    }
}
