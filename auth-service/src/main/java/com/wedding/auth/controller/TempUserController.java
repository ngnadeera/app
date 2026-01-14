package com.wedding.auth.controller;


import com.wedding.auth.domain.entity.UserCredential;
import com.wedding.auth.domain.enums.Role;
import com.wedding.auth.repository.UserCredentialRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/temp")
public class TempUserController {
    private final UserCredentialRepository repo;

    public TempUserController(UserCredentialRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest req) {
        Role role = (req.getRole() == null || req.getRole().isBlank())
                ? Role.USER
                : Role.valueOf(req.getRole().toUpperCase());

        // ⚠️ TEMP ONLY: don't store plain passwords.
        // We'll replace this with BCrypt in Step 5.
        UserCredential user = new UserCredential(
                req.getEmail(),
                "TEMP_HASH_" + req.getPassword(),
                role
        );

        UserCredential saved = repo.save(user);

        // Safer: don't return passwordHash
        return ResponseEntity.ok(
                new SimpleUserResponse(saved.getId(), saved.getEmail(), saved.getRole(), saved.getCreatedAt().toString())
        );
    }

    record SimpleUserResponse(Long id, String email, Role role, String createdAt) {}

}
