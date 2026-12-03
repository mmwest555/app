package web.service.book.tbr.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import web.service.book.tbr.app.dto.UserResponse;
import web.service.book.tbr.app.jpa.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> retrieveAllUsers() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }
}
