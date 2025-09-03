package com.example.library.service;
import com.example.library.domain.AvailabilityStatus;
import com.example.library.domain.Book;
import com.example.library.dto.BookRequest;
import com.example.library.dto.BookResponse;
import com.example.library.event.BookAvailableEvent;
import com.example.library.repository.BookRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.library.service.mapper.BookMapper;

import java.time.LocalDateTime;
import java.util.UUID;
@Service
public class BookService {
    private final BookRepository bookRepository;
    private final ApplicationEventPublisher publisher;
    public BookService(BookRepository bookRepository, ApplicationEventPublisher publisher) {
        this.bookRepository = bookRepository;
        this.publisher = publisher;
    }
    @Transactional
    public BookResponse create(BookRequest req) {
        Book b = BookMapper.toEntity(req);
        b = bookRepository.save(b);
        return BookMapper.toResponse(b);
    }
    @Transactional(readOnly = true)
    public Page<BookResponse> search(String q, Pageable pageable) {
        return bookRepository.search(q, pageable).map(BookMapper::toResponse);
    }
    @Transactional(readOnly = true)
    public Page<BookResponse> list(Pageable pageable) {
        return bookRepository.findAll(pageable).map(BookMapper::toResponse);
    }
    @Transactional(readOnly = true)
    public BookResponse get(UUID id) {
        return bookRepository.findById(id).map(BookMapper::toResponse).orElse(null);
    }
    @Transactional
    public BookResponse update(UUID id, BookRequest req) {
        Book existing = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        BookMapper.updateFromRequest(existing, req);
        existing = bookRepository.save(existing);
        return BookMapper.toResponse(existing);
    }
    @Transactional
    public void softDelete(UUID id) {
        //bookRepository.deleteById(id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        book.setDeletedAt(LocalDateTime.now());
        bookRepository.save(book);

    }
    @Transactional
    public BookResponse updateStatus(UUID id, AvailabilityStatus status) {
        Book b = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        com.example.library.domain.AvailabilityStatus old = b.getAvailabilityStatus();
        b.setAvailabilityStatus(status);
        b = bookRepository.save(b);
        if (old == AvailabilityStatus.BORROWED && status == AvailabilityStatus.AVAILABLE) {
            publisher.publishEvent(new BookAvailableEvent(b.getId()));
        }
        return BookMapper.toResponse(b);
    }
}
