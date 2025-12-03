package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "approval_levels")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalLevel {
    @Id
    private String id;
    
    @Indexed
    private String requestTypeId; // ID loại đơn
    
    @Indexed
    private Integer level; // Cấp duyệt: 1, 2, 3
    
    private String levelName; // Tên cấp duyệt
    private String description; // Mô tả
    
    // Người/Phòng ban có quyền duyệt
    @Indexed
    private ApproverType approverType; // USER, DEPARTMENT, ROLE
    
    private String approverId; // ID người/phòng ban duyệt
    private String approverName; // Tên người/phòng ban (denormalized)
    
    // Quy tắc duyệt
    private boolean isRequired; // Bắt buộc phải duyệt
    private boolean canSkip; // Có thể bỏ qua
    private boolean canDelegate; // Có thể ủy quyền
    
    // Thời gian xử lý
    private Integer timeoutDays; // Số ngày timeout
    private TimeoutAction timeoutAction; // Hành động khi timeout
    
    // Điều kiện duyệt
    private List<ApprovalCondition> conditions; // Điều kiện để được duyệt
    
    // Hành động được phép
    private List<ApprovalAction> allowedActions;
    
    // Thông báo
    private boolean sendNotification; // Gửi thông báo khi có đơn
    private String notificationTemplate; // Template thông báo
    
    @Indexed
    private ApprovalLevelStatus status; // ACTIVE, INACTIVE
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    
    public enum ApproverType {
        USER,           // Người dùng cụ thể
        DEPARTMENT,     // Phòng ban
        ROLE,           // Vai trò
        AUTO            // Tự động duyệt
    }
    
    public enum TimeoutAction {
        AUTO_APPROVE,   // Tự động duyệt
        AUTO_REJECT,    // Tự động từ chối
        ESCALATE,       // Báo cáo cấp trên
        NOTIFY_ONLY     // Chỉ thông báo
    }
    
    public enum ApprovalAction {
        APPROVE,        // Phê duyệt
        REJECT,         // Từ chối
        REQUEST_INFO,   // Yêu cầu bổ sung thông tin
        FORWARD,        // Chuyển tiếp
        COMMENT,        // Ghi chú
        DELEGATE        // Ủy quyền
    }
    
    public enum ApprovalLevelStatus {
        ACTIVE,
        INACTIVE
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApprovalCondition {
        private String field; // Trường dữ liệu cần kiểm tra
        private String operator; // Toán tử: EQUALS, GREATER_THAN, etc.
        private Object value; // Giá trị so sánh
        private String errorMessage; // Thông báo lỗi nếu không thỏa mãn
    }
}
