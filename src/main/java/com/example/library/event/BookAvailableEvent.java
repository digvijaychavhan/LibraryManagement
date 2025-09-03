package com.example.library.event;
import java.util.UUID;
public class BookAvailableEvent {
    private final UUID bookId;
    public BookAvailableEvent(UUID bookId) {
        this.bookId = bookId;
    }
    public UUID getBookId() { return bookId; }
}