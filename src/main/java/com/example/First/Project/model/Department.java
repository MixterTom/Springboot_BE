package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "departments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String code; // VD: "PHONG_DAO_TAO", "KHOA_CNTT"
    
    private String name; // Tên phòng ban/khoa
    private String description; // Mô tả
    
    @Indexed
    private DepartmentType type; // FACULTY, DEPARTMENT, OFFICE
    
    private String parentId; // ID phòng ban cha (nếu có)
    private List<String> childIds; // Danh sách phòng ban con
    
    // Thông tin liên hệ
    private String address;
    private String phoneNumber;
    private String email;
    
    // Người phụ trách
    private String headId; // ID trưởng phòng/trưởng khoa
    private String headName; // Tên trưởng phòng (denormalized)
    
    // Danh sách cán bộ
    private List<String> staffIds; // ID các cán bộ thuộc phòng ban
    
    // Quyền xử lý đơn
    private List<String> allowedRequestTypes; // Các loại đơn được xử lý
    private Integer approvalLevel; // Cấp duyệt: 1-Cố vấn, 2-Khoa, 3-Phòng đào tạo
    
    @Indexed
    private DepartmentStatus status; // ACTIVE, INACTIVE
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    
    public enum DepartmentType {
        FACULTY,        // Khoa
        DEPARTMENT,     // Phòng ban
        OFFICE,         // Văn phòng
        DIVISION        // Bộ phận
    }
    
    public enum DepartmentStatus {
        ACTIVE,
        INACTIVE,
        SUSPENDED
    }
}
