package web.service.book.tbr.app.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_books",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_user_book",
                        columnNames = {"user_id", "book_id"}
                )
        }
)
@lombok.Getter
@lombok.Setter
public class UserBooks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReadingStatus status = ReadingStatus.TBR;

    @Column(name = "current_page")
    private Integer currentPage = 0;

    private Integer rating;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "date_added")
    private LocalDate dateAdded;

    @Column(name = "date_started")
    private LocalDate dateStarted;

    @Column(name = "date_completed")
    private LocalDate dateCompleted;
}
