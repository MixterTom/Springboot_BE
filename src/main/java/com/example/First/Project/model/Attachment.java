package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;

@Document(collection = "attachments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {
    @Id
    private String id;
    
    @Indexed
    private String requestId; // ID đơn yêu cầu
    
    private String fileName; // Tên file gốc
    private String storedFileName; // Tên file lưu trữ
    private String filePath; // Đường dẫn file
    
    private String contentType; // MIME type
    private Long fileSize; // Kích thước file (bytes)
    
    @Indexed
    private String uploadedBy; // ID người upload
    
    private String uploadedByName; // Tên người upload (denormalized)
    
    private LocalDateTime uploadedAt; // Thời gian upload
    
    @Indexed
    private AttachmentStatus status; // Trạng thái file
    
    // Metadata bảo mật
    private String checksum; // MD5/SHA256 checksum
    private boolean isScanned; // Đã quét virus
    private boolean isApproved; // Đã được duyệt
    
    // Thông tin bổ sung
    private String description; // Mô tả file
    private Integer downloadCount; // Số lần tải xuống
    
    public enum AttachmentStatus {
        UPLOADING,   // Đang upload
        UPLOADED,    // Đã upload
        PROCESSING,  // Đang xử lý
        APPROVED,    // Đã duyệt
        REJECTED,    // Bị từ chối
        DELETED      // Đã xóa
    }
}
