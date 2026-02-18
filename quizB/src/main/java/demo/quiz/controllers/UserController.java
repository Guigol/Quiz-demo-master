package demo.quiz.controllers;

import demo.quiz.entities.User;
import demo.quiz.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepo;

    // USERS LIST ARRAY
    @GetMapping
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
}
