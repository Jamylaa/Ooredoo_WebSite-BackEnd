package tn.ooredoo.gestionuser.repository;

import tn.ooredoo.gestionuser.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    List<Notification> findByUserId(Long idUser);
    List<Notification> findByUserIdIsNull();
    List<Notification> findByStatus(Boolean status);
    List<Notification> findByDate(LocalDate date);
    List<Notification> findByUserIdAndStatus(Long idUser, Boolean status);
    List<Notification> findByUserIdIsNullAndStatus(Boolean status);
} 