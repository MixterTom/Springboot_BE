# CẢI TIẾN DATABASE CHO LUỒNG 3 BƯỚC DUYỆT
## Bổ sung và Tối ưu hóa Model cho SRMS

### 1. PHÂN TÍCH THIẾU SÓT TRƯỚC ĐÂY

#### 1.1. Vấn đề đã xác định:
- **Thiếu model quản lý tổ chức**: Không có Department, Faculty
- **User model chưa tối ưu**: Không phân biệt rõ vai trò trong luồng 3 bước duyệt
- **Workflow chưa cụ thể**: Chưa có ApprovalLevel cho từng bước duyệt
- **Thiếu template**: Không có RequestTemplate cho biểu mẫu chuẩn

#### 1.2. Luồng nghiệp vụ cần hỗ trợ:
```
Sinh viên → Cố vấn (Bước 1) → Khoa (Bước 2) → Phòng đào tạo (Bước 3)
```

### 2. CÁC MODEL MỚI ĐÃ BỔ SUNG

#### 2.1. **Department Model** - Quản lý tổ chức
```javascript
{
  _id: ObjectId,
  code: String (unique), // "PHONG_DAO_TAO", "KHOA_CNTT"
  name: String,
  type: String, // FACULTY, DEPARTMENT, OFFICE
  parentId: String, // Cấu trúc phân cấp
  headId: String, // Trưởng phòng/khoa
  staffIds: [String], // Danh sách cán bộ
  allowedRequestTypes: [String], // Loại đơn được xử lý
  approvalLevel: Number, // 1-Cố vấn, 2-Khoa, 3-Phòng đào tạo
  status: String // ACTIVE, INACTIVE
}
```

**Lợi ích**:
- Quản lý cấu trúc tổ chức phân cấp
- Phân quyền xử lý đơn theo phòng ban
- Hỗ trợ workflow 3 bước duyệt

#### 2.2. **ApprovalLevel Model** - Cấp duyệt chi tiết
```javascript
{
  _id: ObjectId,
  requestTypeId: String, // ID loại đơn
  level: Number, // 1, 2, 3
  levelName: String, // "Cố vấn", "Khoa", "Phòng đào tạo"
  approverType: String, // USER, DEPARTMENT, ROLE
  approverId: String, // ID người/phòng duyệt
  isRequired: Boolean, // Bắt buộc duyệt
  timeoutDays: Number, // Thời gian timeout
  allowedActions: [String], // APPROVE, REJECT, REQUEST_INFO
  conditions: [Object] // Điều kiện duyệt
}
```

**Lợi ích**:
- Định nghĩa rõ ràng từng bước duyệt
- Linh hoạt trong cấu hình workflow
- Hỗ trợ timeout và escalation

### 3. CẢI TIẾN CÁC MODEL HIỆN TẠI

#### 3.1. **User Model** - Tối ưu cho vai trò cụ thể
**Thay đổi chính**:
```javascript
// TRƯỚC
role: String // STUDENT, STAFF, ADVISOR, ADMIN

// SAU - Cụ thể hóa vai trò
role: String // STUDENT, ADVISOR, FACULTY_STAFF, TRAINING_STAFF, ADMIN
departmentId: String, // ID phòng ban
departmentName: String, // Tên phòng ban (denormalized)
facultyId: String, // ID khoa
facultyName: String, // Tên khoa (denormalized)
roleSpecificInfo: Object, // Thông tin cụ thể theo vai trò
approvalLevels: [Number] // Cấp duyệt có thể thực hiện: [1,2,3]
```

**Lợi ích**:
- Phân biệt rõ vai trò trong luồng duyệt
- Denormalization tăng hiệu suất query
- Linh hoạt lưu thông tin theo vai trò

#### 3.2. **Request Model** - Bổ sung tracking
**Thay đổi chính**:
```javascript
// Bổ sung thêm
currentApprovalLevel: Number, // Bước duyệt hiện tại: 1, 2, 3
approvalHistory: [{
  level: Number,
  approverId: String,
  action: String,
  timestamp: Date,
  comment: String
}]
```

### 4. LUỒNG NGHIỆP VỤ MỚI

#### 4.1. Quy trình xử lý đơn:
```
1. Sinh viên nộp đơn → status: SUBMITTED, currentApprovalLevel: 1
2. Cố vấn duyệt → currentApprovalLevel: 2 (nếu approve)
3. Khoa duyệt → currentApprovalLevel: 3 (nếu approve)  
4. Phòng đào tạo duyệt → status: APPROVED/REJECTED
```

#### 4.2. Query patterns tối ưu:
```javascript
// Đơn cần cố vấn duyệt
db.requests.find({
  "currentApprovalLevel": 1,
  "status": "SUBMITTED",
  "studentFaculty": advisorFaculty
})

// Đơn cần khoa duyệt
db.requests.find({
  "currentApprovalLevel": 2,
  "status": "IN_PROGRESS"
})

// Đơn cần phòng đào tạo duyệt
db.requests.find({
  "currentApprovalLevel": 3,
  "status": "IN_PROGRESS"
})
```

### 5. INDEX STRATEGY CẢI TIẾN

#### 5.1. Index mới cho hiệu suất:
```javascript
// Users collection
{departmentId: 1, role: 1, status: 1}
{facultyId: 1, role: 1}
{approvalLevels: 1, status: 1}

// Requests collection  
{currentApprovalLevel: 1, status: 1, submittedAt: -1}
{studentFaculty: 1, currentApprovalLevel: 1}
{currentAssigneeId: 1, currentApprovalLevel: 1}

// Departments collection
{type: 1, approvalLevel: 1, status: 1}
{parentId: 1}

// ApprovalLevels collection
{requestTypeId: 1, level: 1}
{approverId: 1, level: 1}
```

### 6. SAMPLE DATA CHO LUỒNG 3 BƯỚC

#### 6.1. Departments:
```javascript
// Phòng Đào tạo
{
  "code": "PHONG_DAO_TAO",
  "name": "Phòng Đào tạo",
  "type": "DEPARTMENT",
  "approvalLevel": 3,
  "allowedRequestTypes": ["ALL"]
}

// Khoa CNTT
{
  "code": "KHOA_CNTT", 
  "name": "Khoa Công nghệ thông tin",
  "type": "FACULTY",
  "approvalLevel": 2,
  "allowedRequestTypes": ["XN_SV", "TAM_NGHI", "HOC_LAI"]
}
```

#### 6.2. ApprovalLevels cho đơn xin xác nhận:
```javascript
[
  {
    "requestTypeId": "xac_nhan_sv_id",
    "level": 1,
    "levelName": "Cố vấn học tập",
    "approverType": "ROLE",
    "approverId": "ADVISOR",
    "isRequired": true,
    "timeoutDays": 3
  },
  {
    "requestTypeId": "xac_nhan_sv_id", 
    "level": 2,
    "levelName": "Khoa",
    "approverType": "DEPARTMENT",
    "approverId": "khoa_cntt_id",
    "isRequired": true,
    "timeoutDays": 5
  },
  {
    "requestTypeId": "xac_nhan_sv_id",
    "level": 3, 
    "levelName": "Phòng Đào tạo",
    "approverType": "DEPARTMENT",
    "approverId": "phong_dao_tao_id",
    "isRequired": true,
    "timeoutDays": 7
  }
]
```

### 7. PERFORMANCE IMPROVEMENTS

#### 7.1. Query optimization:
- **Denormalization**: Lưu tên phòng ban, khoa trong User và Request
- **Compound indexes**: Tối ưu cho các query phổ biến
- **Aggregation pipeline**: Cho báo cáo và thống kê

#### 7.2. Scalability:
- **Sharding key**: `{departmentId: 1, createdAt: 1}` cho requests
- **Read replicas**: Cho các query báo cáo
- **Caching**: Redis cho department info, approval levels

### 8. MIGRATION STRATEGY

#### 8.1. Bước 1: Tạo collections mới
- departments
- approval_levels

#### 8.2. Bước 2: Migrate dữ liệu users
- Thêm departmentId, facultyId
- Cập nhật role values
- Thêm approvalLevels

#### 8.3. Bước 3: Migrate dữ liệu requests  
- Thêm currentApprovalLevel
- Tạo approvalHistory từ request_histories

#### 8.4. Bước 4: Tạo indexes mới
- Tạo compound indexes
- Drop indexes cũ không dùng

### 9. KẾT LUẬN

Các cải tiến này đã giải quyết được:

✅ **Luồng 3 bước duyệt rõ ràng**: Cố vấn → Khoa → Phòng đào tạo
✅ **Quản lý tổ chức phân cấp**: Department model với approval levels  
✅ **Phân quyền chi tiết**: ApprovalLevel cho từng bước duyệt
✅ **Hiệu suất tối ưu**: Denormalization và compound indexes
✅ **Khả năng mở rộng**: Sharding strategy và caching
✅ **Audit trail đầy đủ**: Approval history tracking

Database hiện tại đã sẵn sàng hỗ trợ đầy đủ yêu cầu nghiệp vụ của hệ thống SRMS với luồng 3 bước duyệt cụ thể.
