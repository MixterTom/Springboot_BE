// Script để import dữ liệu mẫu vào MongoDB
// Chạy trong MongoDB Compass hoặc mongo shell

// 1. Import Departments
db.departments.insertMany([
  // Copy nội dung từ departments.json
]);

// 2. Import Users  
db.users.insertMany([
  // Copy nội dung từ users.json
]);

// 3. Import Request Types
db.request_types.insertMany([
  // Copy nội dung từ request-types.json
]);

// 4. Import Requests
db.requests.insertMany([
  // Copy nội dung từ requests.json
]);

print("✅ Import dữ liệu mẫu thành công!");
