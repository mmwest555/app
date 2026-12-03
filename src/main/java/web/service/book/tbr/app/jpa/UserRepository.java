package web.service.book.tbr.app.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import web.service.book.tbr.app.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}
