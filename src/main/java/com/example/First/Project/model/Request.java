package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "requests")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Request {
    @Id
    private String id;
    
    @Indexed
    private String requestNumber; // Số đơn tự động sinh: REQ-YYYYMMDD-XXXX
    
    @Indexed
    private String requestTypeId; // ID của loại đơn
    
    @Indexed
    private String studentId; // ID sinh viên nộp đơn
    
    private String studentName; // Tên sinh viên (denormalized để query nhanh)
    private String studentCode; // Mã số sinh viên
    private String studentClass; // Lớp sinh viên
    private String studentFaculty; // Khoa sinh viên
    
    // Nội dung đơn - dữ liệu động theo form
    private Map<String, Object> formData;
    
    @Indexed
    private RequestStatus status;
    
    @Indexed
    private String currentStepId; // Bước hiện tại trong workflow
    
    private String currentAssigneeId; // Người được giao xử lý hiện tại
    private String currentAssigneeName; // Tên người xử lý (denormalized)
    
    // Thời gian
    private LocalDateTime submittedAt; // Thời gian nộp đơn
    private LocalDateTime expectedCompletionDate; // Ngày dự kiến hoàn thành
    private LocalDateTime actualCompletionDate; // Ngày hoàn thành thực tế
    
    // File đính kèm
    private List<String> attachmentIds;
    
    // Ghi chú từ sinh viên
    private String studentNote;
    
    // Kết quả xử lý
    private String result; // APPROVED, REJECTED, CANCELLED
    private String finalNote; // Ghi chú cuối cùng
    
    // Metadata
    private Integer priority; // 1: Cao, 2: Trung bình, 3: Thấp
    private boolean isUrgent; // Đơn khẩn cấp
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    
    public enum RequestStatus {
        DRAFT,          // Nháp
        SUBMITTED,      // Đã nộp
        IN_PROGRESS,    // Đang xử lý
        PENDING_INFO,   // Chờ bổ sung thông tin
        APPROVED,       // Đã duyệt
        REJECTED,       // Từ chối
        CANCELLED,      // Hủy bỏ
        COMPLETED       // Hoàn thành
    }
}
