# Hệ Thống Quản Lý Bán Trái Cây - Fruit Shop Management System

## 📋 Tổng Quan (Overview)

Ứng dụng **Spring Boot + Thymeleaf** triển khai kiến trúc **3-Tier** với **Dependency Injection**, được thiết kế cho hệ thống quản lý bán hàng trái cây với giao diện web bao gồm:
- ✅ Dashboard với thống kê  
- ✅ Quản lý Sản phẩm (Catalog + Create)
- ✅ Quản lý Kho hàng (Inventory + Alerts)
- ✅ Hệ thống giỏ hàng (Shopping Cart)
- ✅ Xử lý Checkout & Stock Deduction

---

## 🏗️ Kiến Trúc (Architecture)

```
PRESENTATION TIER (Spring Boot + Thymeleaf Web UI)
├─ HomeController (Dashboard)
├─ ProductController (Product Management)
├─ CartController (Shopping & Checkout)
└─ InventoryController (Stock Management)
           ↓
BUSINESS LOGIC TIER (Spring Services)
├─ ProductService (@Service, SINGLETON)
├─ InventoryService (@Service, SINGLETON)
└─ ShoppingCartService (@Service @SessionScope)
           ↓
DATA ACCESS TIER (Spring Repositories)
├─ ProductRepository (@Repository)
└─ InventoryRepository (@Repository)
           ↓
DATABASE (In-memory HashMap)
```

### Tại sao 3-Tier?
- **Rõ ràng**: Mỗi tầng có trách nhiệm riêng
- **Linh hoạt**: Dễ thay đổi logic mà không ảnh hưởng tầng khác
- **Dễ test**: Có thể test từng tầng độc lập
- **Bảo trì**: Dễ tìm code cần sửa

---

## 🔧 Cài Đặt & Chạy (Installation & Execution)

### Yêu cầu
- Java 11+
- Maven 3.6+

### ⚡ Cách Dễ Nhất: Sử dụng Script (Easiest Way: Use Scripts)

**Chạy tests + ứng dụng (với kiểm tra port):**
```bash
./test-and-run.sh
```

> Các script tự động kiểm tra port 8080, dừng process cũ (nếu có), và khởi động ứng dụng

### Cách Nhanh Nhất (3 bước)

```bash
# 1. Vào thư mục project
cd FruitShopSystem

# 2. Build (download dependencies) & run tests
mvn clean install

# 3. Chạy ứng dụng
mvn spring-boot:run
```

**Truy cập**: Mở browser vào `http://localhost:8080`


### Cách Khác: Build và Run tách biệt

```bash
# Build JAR
mvn clean package

# Run JAR file
java -jar target/FruitShopManagement-1.0.0.jar

# Truy cập: http://localhost:8080
```

### 🧪 Chạy Tests (Run Tests)

**Compile and Run All Tests:**
```bash
mvn clean test
```

**Run Specific Test Class:**
```bash
mvn test -Dtest=ProductServiceTest
```

**Run Tests Without Building:**
```bash
mvn test -DskipTests=false
```

**View Test Results:**
```bash
# HTML report location
target/surefire-reports/

# Summary in terminal
mvn test | grep -E "Tests run|Failures|Errors"
```
