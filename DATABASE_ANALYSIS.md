# PHÂN TÍCH DATABASE CHO HỆ THỐNG SRMS
## Student Request Management System - Database Design

### 1. TỔNG QUAN KIẾN TRÚC DATABASE

#### 1.1. Công nghệ sử dụng
- **Database**: MongoDB (NoSQL Document Database)
- **Framework**: Spring Boot với Spring Data MongoDB
- **Connection**: MongoDB Atlas Cloud

#### 1.2. Lý do chọn MongoDB
- **Tính linh hoạt**: Schema động phù hợp với biểu mẫu đơn đa dạng
- **Hiệu suất**: Truy vấn nhanh với index phù hợp
- **Khả năng mở rộng**: Horizontal scaling dễ dàng
- **JSON native**: Phù hợp với REST API và frontend

### 2. THIẾT KẾ COLLECTIONS - CẬP NHẬT CHO LUỒNG 3 BƯỚC DUYỆT

#### 2.1. Collection: `users` - CẢI TIẾN
**Mục đích**: Lưu trữ thông tin người dùng (sinh viên, cán bộ, quản trị)

**Schema chính**:
```javascript
{
  _id: ObjectId,
  username: String (unique, indexed),
  email: String (unique, indexed),
  password: String,
  fullName: String,
  studentId: String,
  phoneNumber: String,
  role: String (indexed), // STUDENT, STAFF, ADVISOR, ADMIN
  department: String,
  faculty: String,
  className: String,
  status: String, // ACTIVE, INACTIVE, SUSPENDED
  allowedRequestTypes: [String],
  createdAt: Date,
  updatedAt: Date
}
```

**Index Strategy**:
- Primary: `_id`
- Unique: `username`, `email`
- Compound: `{role: 1, status: 1}` - Query theo vai trò và trạng thái
- Text: `{fullName: "text", studentId: "text"}` - Tìm kiếm người dùng

#### 2.2. Collection: `request_types`
**Mục đích**: Định nghĩa các loại đơn yêu cầu và biểu mẫu động

**Schema chính**:
```javascript
{
  _id: ObjectId,
  code: String (unique, indexed),
  name: String,
  description: String,
  status: String, // ACTIVE, INACTIVE
  formFields: [{
    fieldName: String,
    fieldLabel: String,
    fieldType: String, // TEXT, TEXTAREA, NUMBER, DATE, etc.
    required: Boolean,
    options: [String],
    validation: Object
  }],
  workflowId: String,
  estimatedProcessingDays: Number,
  processingFee: Number,
  requiredDocuments: [String],
  createdAt: Date
}
```

**Index Strategy**:
- Primary: `_id`
- Unique: `code`
- Single: `{status: 1}` - Query loại đơn active

#### 2.3. Collection: `requests`
**Mục đích**: Lưu trữ các đơn yêu cầu cụ thể

**Schema chính**:
```javascript
{
  _id: ObjectId,
  requestNumber: String (indexed),
  requestTypeId: String (indexed),
  studentId: String (indexed),
  studentName: String, // Denormalized
  studentCode: String,
  studentClass: String,
  studentFaculty: String,
  formData: Object, // Dữ liệu động theo form
  status: String (indexed), // DRAFT, SUBMITTED, IN_PROGRESS, etc.
  currentStepId: String,
  currentAssigneeId: String,
  submittedAt: Date,
  expectedCompletionDate: Date,
  actualCompletionDate: Date,
  attachmentIds: [String],
  priority: Number,
  isUrgent: Boolean,
  createdAt: Date,
  updatedAt: Date
}
```

**Index Strategy**:
- Primary: `_id`
- Single: `requestNumber`, `requestTypeId`, `studentId`, `status`
- Compound: 
  - `{studentId: 1, status: 1, createdAt: -1}` - Đơn của sinh viên
  - `{currentAssigneeId: 1, status: 1}` - Đơn cần xử lý
  - `{status: 1, submittedAt: -1}` - Danh sách đơn theo thời gian
  - `{requestTypeId: 1, status: 1, createdAt: -1}` - Thống kê theo loại đơn

#### 2.4. Collection: `workflows`
**Mục đích**: Định nghĩa quy trình xử lý đơn

**Schema chính**:
```javascript
{
  _id: ObjectId,
  name: String (unique, indexed),
  description: String,
  status: String, // ACTIVE, INACTIVE
  steps: [{
    stepId: String,
    stepName: String,
    order: Number,
    stepType: String, // APPROVAL, REVIEW, NOTIFICATION
    assigneeType: String, // USER, ROLE, DEPARTMENT
    assigneeValue: String,
    nextStepIds: [String],
    timeoutDays: Number,
    allowedActions: [String]
  }],
  createdAt: Date
}
```

**Index Strategy**:
- Primary: `_id`
- Unique: `name`
- Single: `{status: 1}`

#### 2.5. Collection: `request_histories`
**Mục đích**: Lưu trữ lịch sử xử lý đơn

**Schema chính**:
```javascript
{
  _id: ObjectId,
  requestId: String (indexed),
  stepId: String,
  stepName: String,
  actorId: String (indexed),
  actorName: String,
  actorRole: String,
  action: String (indexed), // SUBMIT, APPROVE, REJECT, etc.
  comment: String,
  fromStatus: String,
  toStatus: String,
  actionTime: Date,
  processingTimeMinutes: Number,
  ipAddress: String,
  userAgent: String
}
```

**Index Strategy**:
- Primary: `_id`
- Single: `requestId`, `actorId`, `action`
- Compound: 
  - `{requestId: 1, actionTime: -1}` - Lịch sử theo đơn
  - `{actorId: 1, actionTime: -1}` - Hoạt động của người dùng

#### 2.6. Collection: `notifications`
**Mục đích**: Quản lý thông báo cho người dùng

**Schema chính**:
```javascript
{
  _id: ObjectId,
  recipientId: String (indexed),
  requestId: String,
  type: String (indexed),
  title: String,
  content: String,
  status: String (indexed), // PENDING, SENT, READ, FAILED
  priority: String,
  createdAt: Date,
  sentAt: Date,
  readAt: Date,
  sentViaEmail: Boolean,
  sentViaSms: Boolean,
  sentViaInApp: Boolean
}
```

**Index Strategy**:
- Primary: `_id`
- Single: `recipientId`, `type`, `status`
- Compound: 
  - `{recipientId: 1, status: 1, createdAt: -1}` - Thông báo của user
  - `{status: 1, createdAt: 1}` - Queue xử lý thông báo

#### 2.7. Collection: `attachments`
**Mục đích**: Quản lý file đính kèm

**Schema chính**:
```javascript
{
  _id: ObjectId,
  requestId: String (indexed),
  fileName: String,
  storedFileName: String,
  filePath: String,
  contentType: String,
  fileSize: Number,
  uploadedBy: String (indexed),
  uploadedAt: Date,
  status: String (indexed), // UPLOADED, APPROVED, REJECTED, DELETED
  checksum: String,
  isScanned: Boolean,
  downloadCount: Number
}
```

**Index Strategy**:
- Primary: `_id`
- Single: `requestId`, `uploadedBy`, `status`
- Compound: `{requestId: 1, status: 1}`

### 3. QUAN HỆ GIỮA CÁC COLLECTIONS

#### 3.1. Mối quan hệ chính
```
users (1) -----> (n) requests
request_types (1) -----> (n) requests
workflows (1) -----> (n) request_types
requests (1) -----> (n) request_histories
requests (1) -----> (n) attachments
requests (1) -----> (n) notifications
users (1) -----> (n) notifications
```

#### 3.2. Denormalization Strategy
**Lý do**: Tối ưu hiệu suất truy vấn, giảm số lần join

**Các trường denormalized**:
- `requests.studentName` từ `users.fullName`
- `requests.studentCode` từ `users.studentId`
- `request_histories.actorName` từ `users.fullName`
- `notifications.recipientName` từ `users.fullName`
- `attachments.uploadedByName` từ `users.fullName`

### 4. CHIẾN LƯỢC INDEX VÀ HIỆU SUẤT

#### 4.1. Index quan trọng nhất
1. **Compound Index cho requests**:
   - `{studentId: 1, status: 1, createdAt: -1}` - Dashboard sinh viên
   - `{currentAssigneeId: 1, status: 1}` - Công việc cần xử lý
   - `{status: 1, submittedAt: -1}` - Báo cáo theo thời gian

2. **Text Index cho tìm kiếm**:
   - `users`: `{fullName: "text", studentId: "text"}`
   - `requests`: `{requestNumber: "text", studentName: "text"}`

#### 4.2. Sharding Strategy (cho tương lai)
- **Shard Key**: `{studentId: 1, createdAt: 1}` cho collection `requests`
- **Lý do**: Phân tán đều theo sinh viên và thời gian

#### 4.3. Caching Strategy
- **Redis Cache** cho:
  - Thông tin user session
  - Danh sách request types active
  - Workflow definitions
  - Dashboard counters

### 5. BẢO MẬT VÀ BACKUP

#### 5.1. Security
- **Authentication**: MongoDB Atlas built-in auth
- **Authorization**: Role-based access control
- **Encryption**: At-rest và in-transit
- **Audit**: MongoDB audit logs

#### 5.2. Backup Strategy
- **Automated Backup**: MongoDB Atlas continuous backup
- **Point-in-time Recovery**: 7 ngày
- **Cross-region Replication**: Disaster recovery

### 6. MONITORING VÀ OPTIMIZATION

#### 6.1. Metrics cần theo dõi
- **Performance**: Query execution time, index usage
- **Capacity**: Storage size, connection count
- **Business**: Request processing time, completion rate

#### 6.2. Optimization techniques
- **Index Optimization**: Định kỳ analyze index usage
- **Query Optimization**: Sử dụng aggregation pipeline
- **Data Archiving**: Archive old requests sau 2 năm

### 7. SAMPLE DATA STRUCTURE

#### 7.1. Ví dụ Request Document
```javascript
{
  "_id": "64a1b2c3d4e5f6789012345",
  "requestNumber": "REQ-20241203-0001",
  "requestTypeId": "64a1b2c3d4e5f6789012346",
  "studentId": "64a1b2c3d4e5f6789012347",
  "studentName": "Nguyễn Văn A",
  "studentCode": "SV001",
  "studentClass": "CNTT01",
  "studentFaculty": "Công nghệ thông tin",
  "formData": {
    "reason": "Xin xác nhận để làm hồ sơ xin việc",
    "company": "Công ty ABC",
    "startDate": "2024-01-15",
    "copies": 2
  },
  "status": "IN_PROGRESS",
  "currentStepId": "step_advisor_review",
  "currentAssigneeId": "64a1b2c3d4e5f6789012348",
  "submittedAt": "2024-12-03T10:30:00Z",
  "expectedCompletionDate": "2024-12-10T17:00:00Z",
  "attachmentIds": ["64a1b2c3d4e5f6789012349"],
  "priority": 2,
  "isUrgent": false,
  "createdAt": "2024-12-03T10:30:00Z",
  "updatedAt": "2024-12-03T14:20:00Z"
}
```

### 8. KẾT LUẬN

Database design này đảm bảo:
- **Tính linh hoạt**: Schema động cho biểu mẫu đa dạng
- **Hiệu suất cao**: Index tối ưu cho các query phổ biến
- **Khả năng mở rộng**: Sharding và replication ready
- **Bảo mật**: Encryption và access control
- **Audit trail**: Đầy đủ lịch sử thay đổi

Thiết kế này có thể xử lý hàng triệu đơn yêu cầu với hiệu suất tốt và đáp ứng đầy đủ yêu cầu nghiệp vụ của hệ thống SRMS.
