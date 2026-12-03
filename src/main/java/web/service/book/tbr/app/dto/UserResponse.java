package web.service.book.tbr.app.dto;

import web.service.book.tbr.app.model.Author;
import web.service.book.tbr.app.model.Book;
import web.service.book.tbr.app.model.ReadingStatus;
import web.service.book.tbr.app.model.User;
import web.service.book.tbr.app.model.UserBooks;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record UserResponse(Integer id, String email, LocalDateTime createdAt, List<LibraryEntry> library) {

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getLibrary().stream().map(LibraryEntry::from).toList()
        );
    }

    public record LibraryEntry(
            Integer id, BookDetails book, ReadingStatus status, Integer currentPage, Integer rating,
            String notes, LocalDate dateAdded, LocalDate dateStarted, LocalDate dateCompleted
    ) {
        private static LibraryEntry from(UserBooks entry) {
            return new LibraryEntry(
                    entry.getId(), BookDetails.from(entry.getBook()), entry.getStatus(), entry.getCurrentPage(),
                    entry.getRating(), entry.getNotes(), entry.getDateAdded(), entry.getDateStarted(),
                    entry.getDateCompleted()
            );
        }
    }

    public record BookDetails(
            Integer id, String openLibraryKey, String title, String description, String isbn10, String isbn13,
            Integer pageCount, String publishedDate, Integer coverId, List<AuthorDetails> authors
    ) {
        private static BookDetails from(Book book) {
            return new BookDetails(
                    book.getId(), book.getOpenLibraryKey(), book.getTitle(), book.getDescription(),
                    book.getIsbn10(), book.getIsbn13(), book.getPageCount(), book.getPublishedDate(),
                    book.getCoverId(), book.getAuthors().stream().map(AuthorDetails::from).toList()
            );
        }
    }

    public record AuthorDetails(
            Integer id, String openLibraryKey, String firstName, String lastName, String description
    ) {
        private static AuthorDetails from(Author author) {
            return new AuthorDetails(
                    author.getId(), author.getOpenLibraryKey(), author.getFirstName(), author.getLastName(),
                    author.getDescription()
            );
        }
    }
}
