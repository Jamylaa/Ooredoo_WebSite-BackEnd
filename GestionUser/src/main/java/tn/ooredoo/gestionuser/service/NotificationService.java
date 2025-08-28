package tn.ooredoo.gestionuser.service;
import tn.ooredoo.gestionuser.dto.NotificationDTO;
import java.time.LocalDate;
import java.util.List;

public interface NotificationService {
    
    List<NotificationDTO> getAllNotifications();
    NotificationDTO getNotificationById(Long idNotification);
    NotificationDTO createNotification(NotificationDTO notificationDTO);
    NotificationDTO updateNotification(Long idNotification, NotificationDTO notificationDTO);
    void deleteNotification(Long idNotification);
    List<NotificationDTO> findNotificationsByUserId(Long idUser);
    List<NotificationDTO> findNotificationsByStatus(Boolean status);
    List<NotificationDTO> findNotificationsByDate(LocalDate date);
    List<NotificationDTO> findNotificationsByUserAndStatus(Long idUser, Boolean status);
} 