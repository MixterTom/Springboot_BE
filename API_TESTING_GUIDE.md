# HƯỚNG DẪN TEST API CHO HỆ THỐNG SRMS
## Các công cụ và phương pháp test API

### 🚀 **1. SWAGGER UI (Khuyến nghị)**

#### **Cài đặt và cấu hình:**
1. **Dependency đã thêm vào `pom.xml`:**
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.2.0</version>
</dependency>
```

2. **Chạy ứng dụng:**
```bash
mvn spring-boot:run
```

3. **Truy cập Swagger UI:**
- URL: `http://localhost:8082/swagger-ui.html`
- Hoặc: `http://localhost:8082/swagger-ui/index.html`

#### **Tính năng Swagger UI:**
- ✅ **Giao diện trực quan** - Test API ngay trên web
- ✅ **Tự động generate docs** - Từ annotations trong code
- ✅ **Try it out** - Thực thi API trực tiếp
- ✅ **Schema validation** - Kiểm tra request/response
- ✅ **Authentication support** - Test với JWT/OAuth

#### **Sample API endpoints có sẵn:**
```
GET    /api/v1/requests              - Lấy danh sách đơn yêu cầu
GET    /api/v1/requests/{id}         - Lấy chi tiết đơn
POST   /api/v1/requests              - Tạo đơn mới
PUT    /api/v1/requests/{id}/status  - Cập nhật trạng thái
GET    /api/v1/requests/pending-approval - Đơn cần duyệt
```

---

### 📱 **2. POSTMAN**

#### **Cài đặt:**
- Download: https://www.postman.com/downloads/
- Hoặc dùng Postman Web: https://web.postman.com/

#### **Tạo Collection cho SRMS:**
```json
{
  "info": {
    "name": "SRMS API Collection",
    "description": "Student Request Management System APIs"
  },
  "item": [
    {
      "name": "Get All Requests",
      "request": {
        "method": "GET",
        "header": [],
        "url": {
          "raw": "http://localhost:8082/api/v1/requests",
          "host": ["localhost"],
          "port": "8082",
          "path": ["api", "v1", "requests"]
        }
      }
    },
    {
      "name": "Create Request",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "raw": "{\n  \"requestTypeId\": \"xac_nhan_sv\",\n  \"studentId\": \"sv001\",\n  \"formData\": {\n    \"reason\": \"Xin xác nhận để làm hồ sơ xin việc\",\n    \"company\": \"Công ty ABC\",\n    \"copies\": 2\n  }\n}"
        },
        "url": {
          "raw": "http://localhost:8082/api/v1/requests",
          "host": ["localhost"],
          "port": "8082",
          "path": ["api", "v1", "requests"]
        }
      }
    }
  ]
}
```

#### **Tính năng Postman:**
- ✅ **Environment variables** - Quản lý nhiều môi trường
- ✅ **Pre-request scripts** - Setup data trước khi gọi API
- ✅ **Tests** - Viết test cases tự động
- ✅ **Collections** - Nhóm API theo chức năng
- ✅ **Mock servers** - Tạo mock API

---

### 🔧 **3. CURL (Command Line)**

#### **Các lệnh cơ bản:**

**1. GET Request:**
```bash
curl -X GET "http://localhost:8082/api/v1/requests" \
     -H "Content-Type: application/json"
```

**2. POST Request:**
```bash
curl -X POST "http://localhost:8082/api/v1/requests" \
     -H "Content-Type: application/json" \
     -d '{
       "requestTypeId": "xac_nhan_sv",
       "studentId": "sv001",
       "formData": {
         "reason": "Xin xác nhận để làm hồ sơ xin việc",
         "company": "Công ty ABC",
         "copies": 2
       }
     }'
```

**3. PUT Request:**
```bash
curl -X PUT "http://localhost:8082/api/v1/requests/123/status?status=APPROVED&comment=OK" \
     -H "Content-Type: application/json"
```

**4. GET với parameters:**
```bash
curl -X GET "http://localhost:8082/api/v1/requests/pending-approval?approvalLevel=1&approverId=advisor001" \
     -H "Content-Type: application/json"
```

---

### 🌐 **4. INSOMNIA**

#### **Cài đặt:**
- Download: https://insomnia.rest/download

#### **Tính năng:**
- ✅ **GraphQL support** - Nếu cần dùng GraphQL
- ✅ **Environment templates** - Template cho nhiều môi trường
- ✅ **Code generation** - Generate code cho nhiều ngôn ngữ
- ✅ **Plugin system** - Mở rộng chức năng

---

### 🧪 **5. HTTPIE (Command Line)**

#### **Cài đặt:**
```bash
# Windows
pip install httpie

# macOS
brew install httpie
```

#### **Sử dụng:**
```bash
# GET request
http GET localhost:8082/api/v1/requests

# POST request
http POST localhost:8082/api/v1/requests \
  requestTypeId=xac_nhan_sv \
  studentId=sv001 \
  formData:='{"reason":"Xin xác nhận","company":"ABC","copies":2}'

# PUT request
http PUT localhost:8082/api/v1/requests/123/status \
  status==APPROVED \
  comment=="Đã duyệt"
```

---

### 🔍 **6. BROWSER DEVELOPER TOOLS**

#### **Sử dụng:**
1. Mở Chrome/Firefox Developer Tools (F12)
2. Vào tab **Network**
3. Thực hiện request từ frontend
4. Xem chi tiết request/response

#### **JavaScript Console:**
```javascript
// GET request
fetch('http://localhost:8082/api/v1/requests')
  .then(response => response.json())
  .then(data => console.log(data));

// POST request
fetch('http://localhost:8082/api/v1/requests', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    requestTypeId: 'xac_nhan_sv',
    studentId: 'sv001',
    formData: {
      reason: 'Xin xác nhận để làm hồ sơ xin việc',
      company: 'Công ty ABC',
      copies: 2
    }
  })
})
.then(response => response.json())
.then(data => console.log(data));
```

---

### 🧪 **7. UNIT TESTING VỚI SPRING BOOT**

#### **Test Controller:**
```java
@SpringBootTest
@AutoConfigureTestDatabase
@TestMethodOrder(OrderAnnotation.class)
class RequestControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @Order(1)
    void testGetAllRequests() {
        ResponseEntity<List> response = restTemplate.getForEntity(
            "/api/v1/requests", List.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @Order(2)
    void testCreateRequest() {
        Request newRequest = Request.builder()
            .requestTypeId("xac_nhan_sv")
            .studentId("sv001")
            .formData(Map.of("reason", "Test"))
            .build();

        ResponseEntity<Request> response = restTemplate.postForEntity(
            "/api/v1/requests", newRequest, Request.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody().getId());
    }
}
```

---

### 📊 **8. SO SÁNH CÁC CÔNG CỤ**

| Công cụ | Ưu điểm | Nhược điểm | Phù hợp cho |
|---------|---------|------------|-------------|
| **Swagger UI** | Tự động, trực quan, docs | Cần annotations | Development, Documentation |
| **Postman** | Đầy đủ tính năng, GUI | Cần cài đặt | Testing, Collaboration |
| **cURL** | Nhanh, scripting | Command line | Automation, CI/CD |
| **Insomnia** | Đẹp, GraphQL | Ít plugin | Modern APIs |
| **HTTPie** | Dễ dùng, readable | Command line | Quick testing |
| **Browser Tools** | Có sẵn, debug | Giới hạn | Frontend debugging |
| **Unit Tests** | Tự động, CI/CD | Cần viết code | Regression testing |

---

### 🎯 **KHUYẾN NGHỊ SỬ DỤNG**

#### **Cho Development:**
1. **Swagger UI** - Test nhanh trong quá trình code
2. **Postman** - Test chi tiết và tạo collections
3. **Unit Tests** - Đảm bảo quality

#### **Cho Production:**
1. **Automated Tests** - CI/CD pipeline
2. **Monitoring Tools** - APM tools
3. **Load Testing** - JMeter, Artillery

#### **Workflow đề xuất:**
```
1. Code API → 2. Test với Swagger → 3. Tạo Postman Collection → 
4. Viết Unit Tests → 5. Integration Tests → 6. Deploy
```

---

### 🚀 **BƯỚC TIẾP THEO**

1. **Chạy ứng dụng:**
```bash
mvn clean install
mvn spring-boot:run
```

2. **Truy cập Swagger UI:**
```
http://localhost:8082/swagger-ui.html
```

3. **Test các API endpoints đã tạo**

4. **Tạo Postman Collection cho team**

5. **Viết Unit Tests cho các controller**

Với setup này, bạn có thể test API một cách hiệu quả và chuyên nghiệp! 🎉
