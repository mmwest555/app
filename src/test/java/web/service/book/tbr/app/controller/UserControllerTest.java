package web.service.book.tbr.app.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import web.service.book.tbr.app.jpa.UserRepository;
import web.service.book.tbr.app.model.Author;
import web.service.book.tbr.app.model.Book;
import web.service.book.tbr.app.model.ReadingStatus;
import web.service.book.tbr.app.model.User;
import web.service.book.tbr.app.model.UserBooks;
import web.service.book.tbr.app.service.UserService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class UserControllerTest {

    private UserRepository repository;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        repository = mock(UserRepository.class);
        mockMvc = MockMvcBuilders.standaloneSetup(new UserController(new UserService(repository))).build();
    }

    @Test
    void returnsUsersWithoutRecursiveRelationshipsOrPasswordHashes() throws Exception {
        User user = new User();
        user.setId(1);
        user.setEmail("reader@example.com");
        user.setPasswordHash("secret-hash");
        user.setCreatedAt(LocalDateTime.of(2026, 1, 2, 3, 4));

        Book book = new Book();
        book.setId(2);
        book.setTitle("Example book");
        book.setPageCount(300);

        Author author = new Author();
        author.setId(3);
        author.setFirstName("Example");
        author.setLastName("Author");
        book.getAuthors().add(author);
        author.getBooks().add(book);

        UserBooks entry = new UserBooks();
        entry.setId(4);
        entry.setUser(user);
        entry.setBook(book);
        entry.setStatus(ReadingStatus.READING);
        entry.setCurrentPage(42);
        entry.setDateAdded(LocalDate.of(2026, 1, 3));
        user.getLibrary().add(entry);
        book.getLibraryEntries().add(entry);
        when(repository.findAll()).thenReturn(List.of(user));

        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].email").value("reader@example.com"))
                .andExpect(jsonPath("$[0].createdAt").value("2026-01-02T03:04:00"))
                .andExpect(jsonPath("$[0].passwordHash").doesNotExist())
                .andExpect(jsonPath("$[0].library[0].id").value(4))
                .andExpect(jsonPath("$[0].library[0].status").value("READING"))
                .andExpect(jsonPath("$[0].library[0].currentPage").value(42))
                .andExpect(jsonPath("$[0].library[0].dateAdded").value("2026-01-03"))
                .andExpect(jsonPath("$[0].library[0].user").doesNotExist())
                .andExpect(jsonPath("$[0].library[0].book.title").value("Example book"))
                .andExpect(jsonPath("$[0].library[0].book.pageCount").value(300))
                .andExpect(jsonPath("$[0].library[0].book.libraryEntries").doesNotExist())
                .andExpect(jsonPath("$[0].library[0].book.authors[0].lastName").value("Author"))
                .andExpect(jsonPath("$[0].library[0].book.authors[0].books").doesNotExist());
    }

    @Test
    void returnsEmptyListWhenThereAreNoUsers() throws Exception {
        when(repository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }
}
