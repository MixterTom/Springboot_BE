package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;

@Document(collection = "notifications")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    private String id;
    
    @Indexed
    private String recipientId; // ID người nhận
    
    private String recipientName; // Tên người nhận (denormalized)
    
    @Indexed
    private String requestId; // ID đơn yêu cầu liên quan
    
    private String requestNumber; // Số đơn (denormalized)
    
    @Indexed
    private NotificationType type; // Loại thông báo
    
    private String title; // Tiêu đề thông báo
    private String content; // Nội dung thông báo
    
    @Indexed
    private NotificationStatus status; // Trạng thái thông báo
    
    @Indexed
    private NotificationPriority priority; // Độ ưu tiên
    
    // Thời gian
    private LocalDateTime createdAt; // Thời gian tạo
    private LocalDateTime sentAt; // Thời gian gửi
    private LocalDateTime readAt; // Thời gian đọc
    
    // Kênh gửi
    private boolean sentViaEmail; // Đã gửi qua email
    
    // Metadata
    private String templateId; // ID template thông báo
    private String actionUrl; // URL hành động (nếu có)
    
    public enum NotificationType {
        REQUEST_SUBMITTED,      // Đơn đã được nộp
        REQUEST_APPROVED,       // Đơn được phê duyệt
        REQUEST_REJECTED,       // Đơn bị từ chối
        REQUEST_INFO_REQUIRED,  // Yêu cầu bổ sung thông tin
        REQUEST_ASSIGNED,       // Đơn được giao xử lý
        REQUEST_COMPLETED,      // Đơn hoàn thành
        REQUEST_TIMEOUT,        // Đơn quá hạn xử lý
        SYSTEM_MAINTENANCE,     // Bảo trì hệ thống
        GENERAL_ANNOUNCEMENT    // Thông báo chung
    }
    
    public enum NotificationStatus {
        PENDING,    // Chờ gửi
        SENT,       // Đã gửi
        READ,       // Đã đọc
        FAILED      // Gửi thất bại
    }
    
    public enum NotificationPriority {
        LOW,
        MEDIUM,
        HIGH,
        URGENT
    }
}
