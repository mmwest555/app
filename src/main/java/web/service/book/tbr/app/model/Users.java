package web.service.book.tbr.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Users {

    @Id
    @GeneratedValue
    private Integer id;

    private String userEmail;

    private String password;

    private String firstName;

    private String lastName;

    private LocalDate createdAt;
}
