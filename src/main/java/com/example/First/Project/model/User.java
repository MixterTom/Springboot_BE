package com.example.First.Project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;

    @Indexed(unique = true)
    private String username;
    
    private String password;
    
    @Indexed(unique = true)
    private String email;
    
    private String fullName;
    private String studentId; // Mã số sinh viên (nếu là sinh viên)
    private String phoneNumber;
    
    @Indexed
    private UserRole role; // STUDENT, ADVISOR, FACULTY_STAFF, TRAINING_STAFF, ADMIN
    
    private String departmentId; // ID Khoa/Phòng ban
    private String departmentName; // Tên Khoa/Phòng ban (denormalized)
    private String facultyId; // ID Khoa (cho sinh viên)
    private String facultyName; // Tên Khoa (denormalized)
    private String className; // Lớp (cho sinh viên)
    
    // Thông tin cụ thể theo vai trò (dạng Map để linh hoạt)
    private Map<String, Object> roleSpecificInfo; // Thông tin cụ thể theo vai trò
    
    @Indexed
    private UserStatus status; // ACTIVE, INACTIVE, SUSPENDED
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
    
    // Quyền xử lý các loại đơn (cho cán bộ)
    private List<String> allowedRequestTypes;
    
    // Cấp duyệt có thể thực hiện
    private List<Integer> approvalLevels; // 1-Cố vấn, 2-Khoa, 3-Phòng đào tạo
    
    // Thông tin bổ sung
    private String avatar;
    private String address;
    
    public enum UserRole {
        STUDENT,    // Sinh viên
        STAFF,      // Cán bộ phòng đào tạo
        ADVISOR,    // Cố vấn học tập
        ADMIN       // Quản trị viên
    }
    
    public enum UserStatus {
        ACTIVE,
        INACTIVE,
        SUSPENDED
    }
}
