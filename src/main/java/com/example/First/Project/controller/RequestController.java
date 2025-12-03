package com.example.First.Project.controller;

import com.example.First.Project.model.Request;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/requests")
@Tag(name = "Request Management", description = "API quản lý đơn yêu cầu sinh viên")
public class RequestController {

    @Operation(summary = "Lấy danh sách tất cả đơn yêu cầu", 
               description = "Trả về danh sách tất cả đơn yêu cầu trong hệ thống")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lấy danh sách thành công"),
        @ApiResponse(responseCode = "500", description = "Lỗi server")
    })
    @GetMapping
    public ResponseEntity<List<Request>> getAllRequests(
            @Parameter(description = "Trạng thái đơn yêu cầu") 
            @RequestParam(required = false) String status,
            @Parameter(description = "ID sinh viên") 
            @RequestParam(required = false) String studentId) {
        
        // Sample data cho demo
        Request sampleRequest = Request.builder()
                .id("64a1b2c3d4e5f6789012345")
                .requestNumber("REQ-20241203-0001")
                .requestTypeId("xac_nhan_sv")
                .studentId("sv001")
                .studentName("Nguyễn Văn A")
                .studentCode("SV001")
                .studentClass("CNTT01")
                .studentFaculty("Công nghệ thông tin")
                .formData(Map.of(
                    "reason", "Xin xác nhận để làm hồ sơ xin việc",
                    "company", "Công ty ABC",
                    "copies", 2
                ))
                .status(Request.RequestStatus.SUBMITTED)
                .currentStepId("step_advisor_review")
                .submittedAt(LocalDateTime.now().minusDays(1))
                .expectedCompletionDate(LocalDateTime.now().plusDays(7))
                .priority(2)
                .isUrgent(false)
                .createdAt(LocalDateTime.now().minusDays(1))
                .build();
        
        return ResponseEntity.ok(Arrays.asList(sampleRequest));
    }

    @Operation(summary = "Lấy chi tiết đơn yêu cầu", 
               description = "Trả về thông tin chi tiết của một đơn yêu cầu")
    @GetMapping("/{requestId}")
    public ResponseEntity<Request> getRequestById(
            @Parameter(description = "ID của đơn yêu cầu") 
            @PathVariable String requestId) {
        
        Request sampleRequest = Request.builder()
                .id(requestId)
                .requestNumber("REQ-20241203-0001")
                .requestTypeId("xac_nhan_sv")
                .studentId("sv001")
                .studentName("Nguyễn Văn A")
                .studentCode("SV001")
                .studentClass("CNTT01")
                .studentFaculty("Công nghệ thông tin")
                .formData(Map.of(
                    "reason", "Xin xác nhận để làm hồ sơ xin việc",
                    "company", "Công ty ABC",
                    "copies", 2
                ))
                .status(Request.RequestStatus.SUBMITTED)
                .currentStepId("step_advisor_review")
                .submittedAt(LocalDateTime.now().minusDays(1))
                .expectedCompletionDate(LocalDateTime.now().plusDays(7))
                .priority(2)
                .isUrgent(false)
                .createdAt(LocalDateTime.now().minusDays(1))
                .build();
        
        return ResponseEntity.ok(sampleRequest);
    }

    @Operation(summary = "Tạo đơn yêu cầu mới", 
               description = "Sinh viên tạo đơn yêu cầu mới")
    @PostMapping
    public ResponseEntity<Request> createRequest(@RequestBody Request request) {
        // Simulate creating new request
        request.setId("64a1b2c3d4e5f6789012346");
        request.setRequestNumber("REQ-20241203-0002");
        request.setStatus(Request.RequestStatus.DRAFT);
        request.setCreatedAt(LocalDateTime.now());
        
        return ResponseEntity.ok(request);
    }

    @Operation(summary = "Cập nhật trạng thái đơn yêu cầu", 
               description = "Cán bộ cập nhật trạng thái đơn yêu cầu (duyệt/từ chối)")
    @PutMapping("/{requestId}/status")
    public ResponseEntity<Request> updateRequestStatus(
            @Parameter(description = "ID của đơn yêu cầu") 
            @PathVariable String requestId,
            @Parameter(description = "Trạng thái mới") 
            @RequestParam String status,
            @Parameter(description = "Ghi chú") 
            @RequestParam(required = false) String comment) {
        
        Request updatedRequest = Request.builder()
                .id(requestId)
                .requestNumber("REQ-20241203-0001")
                .status(Request.RequestStatus.valueOf(status))
                .updatedAt(LocalDateTime.now())
                .build();
        
        return ResponseEntity.ok(updatedRequest);
    }

    @Operation(summary = "Lấy đơn cần duyệt theo cấp", 
               description = "Lấy danh sách đơn cần duyệt theo cấp (1-Cố vấn, 2-Khoa, 3-Phòng đào tạo)")
    @GetMapping("/pending-approval")
    public ResponseEntity<List<Request>> getPendingRequests(
            @Parameter(description = "Cấp duyệt (1, 2, 3)") 
            @RequestParam Integer approvalLevel,
            @Parameter(description = "ID người duyệt") 
            @RequestParam(required = false) String approverId) {
        
        Request pendingRequest = Request.builder()
                .id("64a1b2c3d4e5f6789012347")
                .requestNumber("REQ-20241203-0003")
                .requestTypeId("xac_nhan_sv")
                .studentId("sv002")
                .studentName("Trần Thị B")
                .studentCode("SV002")
                .status(Request.RequestStatus.IN_PROGRESS)
                .currentStepId("step_level_" + approvalLevel)
                .submittedAt(LocalDateTime.now().minusHours(2))
                .priority(1)
                .isUrgent(true)
                .build();
        
        return ResponseEntity.ok(Arrays.asList(pendingRequest));
    }
}
