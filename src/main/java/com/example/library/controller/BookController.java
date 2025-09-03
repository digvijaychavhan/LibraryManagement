package com.example.library.controller;
import com.example.library.dto.BookRequest;
import com.example.library.dto.BookResponse;
import com.example.library.dto.BookStatusUpdateRequest;
import com.example.library.service.BookService;
import com.example.library.domain.AvailabilityStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.UUID;
@RestController
@RequestMapping("/api/v1/books")
@Validated
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) { this.bookService = bookService; }
    @PostMapping
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest req) {
        BookResponse created = bookService.create(req);
        return ResponseEntity.status(201).body(created);
    }
    @GetMapping
    public Page<BookResponse> list(@PageableDefault(size = 20) Pageable pageable) {
        return bookService.list(pageable);
    }
    @GetMapping("/search")
    public Page<BookResponse> search(@RequestParam String q, @PageableDefault(size = 20) Pageable pageable) {
        return bookService.search(q, pageable);
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> get(@PathVariable UUID id) {
        BookResponse b = bookService.get(id);
        return b == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> update(@PathVariable UUID id, @Valid @RequestBody BookRequest req) {
        BookResponse updated = bookService.update(id, req);
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        bookService.softDelete(id);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<BookResponse> updateStatus(@PathVariable UUID id, @Valid @RequestBody BookStatusUpdateRequest req) {
        BookResponse resp = bookService.updateStatus(id, req.getAvailabilityStatus());
        return ResponseEntity.accepted().body(resp);
    }
}
