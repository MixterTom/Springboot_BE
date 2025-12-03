package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "request_types")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestType {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String code; // VD: "XN_SV", "TAM_NGHI", "HOC_LAI"
    
    private String name; // Tên loại đơn
    private String description; // Mô tả chi tiết
    
    private RequestTypeStatus status; // ACTIVE, INACTIVE
    
    // Biểu mẫu động - các trường cần điền
    private List<FormField> formFields;
    
    // Workflow ID tương ứng
    private String workflowId;
    
    // Thời gian xử lý dự kiến (ngày)
    private Integer estimatedProcessingDays;
    
    // Phí xử lý (nếu có)
    private Double processingFee;
    
    // Tài liệu cần thiết
    private List<String> requiredDocuments;
    
    // Điều kiện áp dụng
    private Map<String, Object> conditions;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    
    public enum RequestTypeStatus {
        ACTIVE,
        INACTIVE
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FormField {
        private String fieldName;
        private String fieldLabel;
        private FieldType fieldType;
        private boolean required;
        private String placeholder;
        private List<String> options; // Cho dropdown, radio, checkbox
        private Map<String, Object> validation; // Quy tắc validation
        private Integer order; // Thứ tự hiển thị
        
        public enum FieldType {
            TEXT,
            TEXTAREA,
            NUMBER,
            DATE,
            EMAIL,
            PHONE,
            DROPDOWN,
            RADIO,
            CHECKBOX,
            FILE
        }
    }
}
