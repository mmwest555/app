package web.service.book.tbr.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Book {

    @Id
    @GeneratedValue
    private Integer id;

    private Integer open_library_key;

    private String title;

    private String description;

    private String isbn_10;

    private String isbn_13;

    private String cover_id;

    private LocalDate published_date;

    private LocalDate created_at;

    private LocalDate updated_at;

}
