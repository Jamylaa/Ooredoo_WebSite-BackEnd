package tn.ooredoo.gestionuser.service.impl;

import tn.ooredoo.gestionuser.dto.NotificationDTO;
import tn.ooredoo.gestionuser.exception.ResourceNotFoundException;
import tn.ooredoo.gestionuser.model.Notification;
import tn.ooredoo.gestionuser.repository.NotificationRepository;
import tn.ooredoo.gestionuser.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationServiceImpl implements NotificationService {
    
    private final NotificationRepository notificationRepository;
    
    @Autowired
    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;}
    
    @Override
    public List<NotificationDTO> getAllNotifications() {
        // Get both user-specific and system-wide notifications
        List<Notification> allNotifications = notificationRepository.findAll();
        return allNotifications.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList()); }
    
    @Override
    public NotificationDTO getNotificationById(Long idNotification) {
        Notification notification = notificationRepository.findById(idNotification)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id: " + idNotification));
        return convertToDTO(notification);}
    
    @Override
    public NotificationDTO createNotification(NotificationDTO notificationDTO) {
        Notification notification = convertToEntity(notificationDTO);
        Notification savedNotification = notificationRepository.save(notification);
        return convertToDTO(savedNotification);}
    
    @Override
    public NotificationDTO updateNotification(Long idNotification, NotificationDTO notificationDTO) {
        Notification existingNotification = notificationRepository.findById(idNotification)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id: " + idNotification));
        
        existingNotification.setDate(notificationDTO.getDate());
        existingNotification.setContent(notificationDTO.getContent());
        existingNotification.setStatus(notificationDTO.getStatus());
        existingNotification.setUserId(notificationDTO.getUserId());
        
        Notification updatedNotification = notificationRepository.save(existingNotification);
        return convertToDTO(updatedNotification); }
    
    @Override
    public void deleteNotification(Long idNotification) {
        if (!notificationRepository.existsById(idNotification)) {
            throw new ResourceNotFoundException("Notification not found with id: " + idNotification);
        }
        notificationRepository.deleteById(idNotification); }
    
    @Override
    public List<NotificationDTO> findNotificationsByUserId(Long idUser) {
        if (idUser == null || idUser == 0) {
            // Get system-wide notifications (no specific user)
            return notificationRepository.findByUserIdIsNull().stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
        
        // Get user-specific notifications
        return notificationRepository.findByUserId(idUser).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<NotificationDTO> findNotificationsByStatus(Boolean status) {
        return notificationRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<NotificationDTO> findNotificationsByDate(LocalDate date) {
        return notificationRepository.findByDate(date).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<NotificationDTO> findNotificationsByUserAndStatus(Long idUser, Boolean status) {
        if (idUser == null || idUser == 0) {
            // Get system-wide notifications with the specified status
            return notificationRepository.findByUserIdIsNullAndStatus(status).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
        
        // Get user-specific notifications with the specified status
        return notificationRepository.findByUserIdAndStatus(idUser, status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private NotificationDTO convertToDTO(Notification notification) {
        return new NotificationDTO(
                notification.getIdNotification(),
                notification.getDate(),
                notification.getContent(),
                notification.getStatus(),
                notification.getUserId()
        );
    }
    
    private Notification convertToEntity(NotificationDTO notificationDTO) {
        Notification notification = new Notification();
        notification.setIdNotification(notificationDTO.getIdNotification());
        notification.setDate(notificationDTO.getDate());
        notification.setContent(notificationDTO.getContent());
        notification.setStatus(notificationDTO.getStatus());
        notification.setUserId(notificationDTO.getUserId());
        
        return notification;
    }
} 