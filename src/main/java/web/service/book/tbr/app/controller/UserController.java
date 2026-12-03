package web.service.book.tbr.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import web.service.book.tbr.app.dto.UserResponse;
import web.service.book.tbr.app.service.UserService;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(path = "/api/v1/users")
    public List<UserResponse> retrieveAllUsers() {
        return userService.retrieveAllUsers();
    }

}
