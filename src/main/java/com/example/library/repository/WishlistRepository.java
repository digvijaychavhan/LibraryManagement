package com.example.library.repository;
import com.example.library.domain.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;
public interface WishlistRepository extends JpaRepository<Wishlist, UUID> {
    List<Wishlist> findByBook_Id(UUID bookId);
    boolean existsByUser_IdAndBook_Id(UUID userId, UUID bookId);
}