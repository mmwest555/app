package web.service.book.tbr.app.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "books")
@NoArgsConstructor
@lombok.Getter
@lombok.Setter
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "open_library_key", unique = true)
    private String openLibraryKey;

    @Column(nullable = false, length = 1000)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "isbn_10")
    private String isbn10;

    @Column(name = "isbn_13")
    private String isbn13;

    @Column(name = "page_count")
    private Integer pageCount;

    @Column(name = "published_date")
    private String publishedDate;

    @Column(name = "cover_id")
    private Long coverId;

    @ManyToMany
    @JoinTable(
            name = "book_authors",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> authors = new HashSet<>();

    @OneToMany(mappedBy = "book")
    private List<UserBooks> libraryEntries = new ArrayList<>();

    public Book(Integer id, String openLibraryKey, String title, String description, String isbn10, String isbn13, Integer pageCount, String publishedDate, Long coverId, Set<Author> authors, List<UserBooks> libraryEntries) {
        this.id = id;
        this.openLibraryKey = openLibraryKey;
        this.title = title;
        this.description = description;
        this.isbn10 = isbn10;
        this.isbn13 = isbn13;
        this.pageCount = pageCount;
        this.publishedDate = publishedDate;
        this.coverId = coverId;
        this.authors = authors;
        this.libraryEntries = libraryEntries;
    }
}
