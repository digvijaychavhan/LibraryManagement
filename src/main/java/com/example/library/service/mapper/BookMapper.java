package com.example.library.service.mapper;
import com.example.library.domain.Book;
import com.example.library.dto.BookRequest;
import com.example.library.dto.BookResponse;
public class BookMapper {
    public static BookResponse toResponse(Book b) {
        if (b == null) return null;
        BookResponse r = new BookResponse();
        r.setId(b.getId());
        r.setTitle(b.getTitle());
        r.setAuthor(b.getAuthor());
        r.setIsbn(b.getIsbn());
        r.setPublishedYear(b.getPublishedYear());
        r.setAvailabilityStatus(b.getAvailabilityStatus());
        r.setCreatedAt(b.getCreatedAt());
        r.setUpdatedAt(b.getUpdatedAt());
        return r;
    }
    public static Book toEntity(BookRequest req) {
        if (req == null) return null;
        Book b = new Book();
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        b.setIsbn(req.getIsbn());
        b.setPublishedYear(req.getPublishedYear());
        b.setAvailabilityStatus(req.getAvailabilityStatus());
        return b;
    }
    public static void updateFromRequest(Book existing, BookRequest req) {
        existing.setTitle(req.getTitle());
        existing.setAuthor(req.getAuthor());
        existing.setIsbn(req.getIsbn());
        existing.setPublishedYear(req.getPublishedYear());
        existing.setAvailabilityStatus(req.getAvailabilityStatus());
    }
}
