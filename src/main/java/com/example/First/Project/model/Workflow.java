package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "workflows")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Workflow {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String name; // Tên workflow
    
    private String description; // Mô tả
    
    @Indexed
    private WorkflowStatus status; // ACTIVE, INACTIVE
    
    // Danh sách các bước trong workflow
    private List<WorkflowStep> steps;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    
    public enum WorkflowStatus {
        ACTIVE,
        INACTIVE
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkflowStep {
        private String stepId;
        private String stepName;
        private String description;
        private Integer order; // Thứ tự bước
        
        private StepType stepType; // APPROVAL, REVIEW, NOTIFICATION
        
        // Người xử lý
        private AssigneeType assigneeType; // USER, ROLE, DEPARTMENT
        private String assigneeValue; // ID user, role hoặc department
        
        // Điều kiện chuyển bước
        private List<String> nextStepIds; // Các bước tiếp theo có thể
        private List<StepCondition> conditions; // Điều kiện để chuyển bước
        
        // Thời gian xử lý
        private Integer timeoutDays; // Số ngày timeout
        private String timeoutAction; // Hành động khi timeout: AUTO_APPROVE, ESCALATE, NOTIFY
        
        // Quyền hành động
        private List<StepAction> allowedActions;
        
        public enum StepType {
            APPROVAL,      // Phê duyệt
            REVIEW,        // Xem xét
            NOTIFICATION   // Thông báo
        }
        
        public enum AssigneeType {
            USER,          // Người dùng cụ thể
            ROLE,          // Vai trò
            DEPARTMENT     // Phòng ban
        }
        
        public enum StepAction {
            APPROVE,       // Phê duyệt
            REJECT,        // Từ chối
            REQUEST_INFO,  // Yêu cầu bổ sung thông tin
            FORWARD,       // Chuyển tiếp
            COMMENT        // Ghi chú
        }
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StepCondition {
        private String field; // Trường dữ liệu
        private String operator; // Toán tử: EQUALS, NOT_EQUALS, CONTAINS, etc.
        private Object value; // Giá trị so sánh
        private String nextStepId; // Bước tiếp theo nếu điều kiện đúng
    }
}
