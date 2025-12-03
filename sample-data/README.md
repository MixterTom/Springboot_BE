# DỮ LIỆU MẪU CHO HỆ THỐNG SRMS

## 📋 **Danh sách file dữ liệu:**

1. **`departments.json`** - Phòng ban/Khoa
2. **`users.json`** - Người dùng (sinh viên, cán bộ)
3. **`request-types.json`** - Loại đơn yêu cầu
4. **`requests.json`** - Đơn yêu cầu mẫu
5. **`import-script.js`** - Script import vào MongoDB

## 🚀 **Cách import dữ liệu:**

### **Phương pháp 1: MongoDB Compass**
1. Mở MongoDB Compass
2. Kết nối tới database
3. Tạo collections: `departments`, `users`, `request_types`, `requests`
4. Import từng file JSON vào collection tương ứng

### **Phương pháp 2: MongoDB Shell**
```bash
mongoimport --uri="mongodb+srv://..." --collection=departments --file=departments.json --jsonArray
mongoimport --uri="mongodb+srv://..." --collection=users --file=users.json --jsonArray
mongoimport --uri="mongodb+srv://..." --collection=request_types --file=request-types.json --jsonArray
mongoimport --uri="mongodb+srv://..." --collection=requests --file=requests.json --jsonArray
```

## 📊 **Dữ liệu mẫu bao gồm:**

### **Departments (3 records):**
- Phòng Đào tạo (Level 3 - Final approval)
- Khoa CNTT (Level 2 - Faculty approval)  
- Khoa Kinh tế (Level 2 - Faculty approval)

### **Users (5 records):**
- **Admin Đào tạo** - Nguyễn Văn Quản (TRAINING_STAFF)
- **Trưởng khoa CNTT** - Trần Thị Hoa (FACULTY_STAFF)
- **Cố vấn CNTT** - Lê Văn Minh (ADVISOR)
- **Sinh viên 1** - Nguyễn Văn A (STUDENT)
- **Sinh viên 2** - Trần Thị B (STUDENT)

### **Request Types (3 types):**
- **Xác nhận sinh viên** - Administrative
- **Tạm nghỉ học** - Academic  
- **Học lại môn học** - Academic

### **Requests (3 samples):**
- **REQ-20241203-0001** - Đang xử lý (Level 2)
- **REQ-20241203-0002** - Mới nộp (Level 1)
- **REQ-20241201-0001** - Đã hoàn thành

## 🔐 **Thông tin đăng nhập test:**

| Username | Password | Role | Mô tả |
|----------|----------|------|-------|
| `admin_daotao` | `password123` | TRAINING_STAFF | Quản lý phòng đào tạo |
| `truong_khoa_cntt` | `password123` | FACULTY_STAFF | Trưởng khoa CNTT |
| `co_van_cntt01` | `password123` | ADVISOR | Cố vấn học tập |
| `sv001` | `password123` | STUDENT | Sinh viên Nguyễn Văn A |
| `sv002` | `password123` | STUDENT | Sinh viên Trần Thị B |

## 🎯 **Test scenarios:**

1. **Sinh viên nộp đơn mới**
2. **Cố vấn duyệt đơn (Level 1)**
3. **Khoa duyệt đơn (Level 2)**
4. **Phòng đào tạo duyệt cuối (Level 3)**
5. **Theo dõi trạng thái đơn**

Dữ liệu này sẽ giúp test đầy đủ workflow 3 cấp duyệt của hệ thống SRMS! 🎉
