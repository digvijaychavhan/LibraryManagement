package com.example.library.service;
import com.example.library.event.BookAvailableEvent;
import com.example.library.repository.WishlistRepository;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class NotificationService {
    private final WishlistRepository wishlistRepository;
    private final Executor notificationExecutor;
    private final Logger log = LoggerFactory.getLogger(NotificationService.class);
    public NotificationService(WishlistRepository wishlistRepository, Executor notificationExecutor) {
        this.wishlistRepository = wishlistRepository;
        this.notificationExecutor = notificationExecutor;
    }
    @Async("notificationExecutor")
    @EventListener
    public void handleBookAvailable(BookAvailableEvent ev) {
        UUID bookId = ev.getBookId();
        // fetch wishlisters
        List<?> wishlisters = wishlistRepository.findByBook_Id(bookId);
        // For demo, we only log notification prepared messages. In prod: enqueue email/push
        wishlisters.forEach(w -> log.info("Notification prepared for user_id: {}: Book [{}] is now available.", (Object)w, bookId));
    }
}
