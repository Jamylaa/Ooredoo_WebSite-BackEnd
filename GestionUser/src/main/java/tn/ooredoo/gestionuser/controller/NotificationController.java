package tn.ooredoo.gestionuser.controller;
import tn.ooredoo.gestionuser.dto.NotificationDTO;
import tn.ooredoo.gestionuser.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    
    private final NotificationService notificationService;
    
    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    
    @GetMapping
    public ResponseEntity<List<NotificationDTO>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }
    
    @GetMapping("/{idNotification}")
    public ResponseEntity<NotificationDTO> getNotificationById(@PathVariable Long idNotification) {
        return ResponseEntity.ok(notificationService.getNotificationById(idNotification));
    }
    
    @PostMapping
    public ResponseEntity<NotificationDTO> createNotification(@Valid @RequestBody NotificationDTO notificationDTO) {
        return new ResponseEntity<>(notificationService.createNotification(notificationDTO), HttpStatus.CREATED);
    }

    
    @PutMapping("/{idNotification}")
    public ResponseEntity<NotificationDTO> updateNotification(
            @PathVariable Long idNotification, @Valid @RequestBody NotificationDTO notificationDTO) {
        return ResponseEntity.ok(notificationService.updateNotification(idNotification, notificationDTO));
    }
    
    @DeleteMapping("/{idNotification}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long idNotification) {
        notificationService.deleteNotification(idNotification);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/user/{idUser}")
    public ResponseEntity<List<NotificationDTO>> findNotificationsByUserId(@PathVariable Long idUser) {
        return ResponseEntity.ok(notificationService.findNotificationsByUserId(idUser));
    }
    
    @GetMapping("/status")
    public ResponseEntity<List<NotificationDTO>> findNotificationsByStatus(@RequestParam Boolean status) {
        return ResponseEntity.ok(notificationService.findNotificationsByStatus(status));
    }
    
    @GetMapping("/date")
    public ResponseEntity<List<NotificationDTO>> findNotificationsByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(notificationService.findNotificationsByDate(date));
    }
    
    @GetMapping("/user/{idUser}/status")
    public ResponseEntity<List<NotificationDTO>> findNotificationsByUserAndStatus(
            @PathVariable Long idUser, @RequestParam Boolean status) {
        return ResponseEntity.ok(notificationService.findNotificationsByUserAndStatus(idUser, status));
    }
} 