package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;

@Document(collection = "request_histories")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestHistory {
    @Id
    private String id;
    
    @Indexed
    private String requestId; // ID của đơn yêu cầu
    
    @Indexed
    private String stepId; // ID bước trong workflow
    
    private String stepName; // Tên bước
    
    @Indexed
    private String actorId; // ID người thực hiện hành động
    
    private String actorName; // Tên người thực hiện (denormalized)
    private String actorRole; // Vai trò người thực hiện
    
    @Indexed
    private HistoryAction action; // Hành động thực hiện
    
    private String comment; // Ghi chú/Lý do
    
    private String fromStatus; // Trạng thái trước
    private String toStatus; // Trạng thái sau
    
    private String fromStepId; // Bước trước
    private String toStepId; // Bước sau
    
    private String fromAssigneeId; // Người xử lý trước
    private String toAssigneeId; // Người xử lý sau
    
    // Thời gian xử lý
    private LocalDateTime actionTime; // Thời gian thực hiện hành động
    private Long processingTimeMinutes; // Thời gian xử lý (phút)
    
    // Metadata
    private String ipAddress; // IP thực hiện
    private String userAgent; // User agent
    
    public enum HistoryAction {
        SUBMIT,         // Nộp đơn
        APPROVE,        // Phê duyệt
        REJECT,         // Từ chối
        REQUEST_INFO,   // Yêu cầu bổ sung thông tin
        PROVIDE_INFO,   // Cung cấp thông tin bổ sung
        FORWARD,        // Chuyển tiếp
        ASSIGN,         // Giao việc
        COMMENT,        // Ghi chú
        CANCEL,         // Hủy bỏ
        COMPLETE,       // Hoàn thành
        TIMEOUT,        // Hết hạn xử lý
        ESCALATE        // Báo cáo cấp trên
    }
}
