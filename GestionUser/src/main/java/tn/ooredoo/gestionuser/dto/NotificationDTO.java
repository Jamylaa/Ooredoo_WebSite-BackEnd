package tn.ooredoo.gestionuser.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {
    
    private Long idNotification;
    private LocalDate date;
    private String content;
    private Boolean status;
    private Long userId;
} 