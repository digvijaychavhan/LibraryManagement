package com.example.library.controller;
import com.example.library.domain.User;
import com.example.library.domain.Wishlist;
import com.example.library.repository.BookRepository;
import com.example.library.repository.UserRepository;
import com.example.library.repository.WishlistRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserRepository userRepository;
    private final WishlistRepository wishlistRepository;
    private final BookRepository bookRepository;
    public UserController(UserRepository userRepository, WishlistRepository wishlistRepository, BookRepository bookRepository) {
        this.userRepository = userRepository;
        this.wishlistRepository = wishlistRepository;
        this.bookRepository = bookRepository;
    }
    @PostMapping
    public ResponseEntity<User> create(@Valid @RequestBody User user) {
        User saved = userRepository.save(user);
        return ResponseEntity.status(201).body(saved);
    }
    @PostMapping("/{uid}/wishlists")
    public ResponseEntity<Void> addWishlist(@PathVariable UUID uid, @RequestParam UUID bookId) {
        if (wishlistRepository.existsByUser_IdAndBook_Id(uid, bookId)) return ResponseEntity.ok().build();
        User user = userRepository.findById(uid).orElseThrow();
        var book = bookRepository.findById(bookId).orElseThrow();
        Wishlist w = new Wishlist();
        w.setUser(user);
        w.setBook(book);
        wishlistRepository.save(w);
        return ResponseEntity.status(201).build();
    }
    @GetMapping("/{uid}/wishlists")
    public ResponseEntity<List<Wishlist>> get(@PathVariable UUID uid) {
        List<Wishlist> list = wishlistRepository.findAll().stream().filter(w -> w.getUser().getId().equals(uid)).toList();
        return ResponseEntity.ok(list);
    }
}
