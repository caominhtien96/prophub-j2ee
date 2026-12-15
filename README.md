# PropHub — Nền tảng Tìm kiếm & Quản lý Bất động sản

Ứng dụng web tìm kiếm, đăng tin, kiểm duyệt và đặt lịch xem bất động sản phục vụ đồ án học phần **Phát triển ứng dụng với J2EE (Spring Boot)** — Trường Đại học Công nghệ TP. HCM (HUTECH).

- **Website trực tuyến (Live Demo):** [https://prophub.tail3d1b90.ts.net](https://prophub.tail3d1b90.ts.net)
- **Kho mã nguồn:** [https://github.com/caominhtien96/prophub-j2ee](https://github.com/caominhtien96/prophub-j2ee)

## 1. Công nghệ sử dụng

- **Backend:** Java 21, Spring Boot 3.4.5, Spring Web, Spring Data JPA, Spring Security 6, Spring Validation, Spring Mail, Lombok
- **Frontend:** Thymeleaf + Thymeleaf Layout Dialect + Tailwind CSS (CDN) + Alpine.js + Leaflet.js (OpenStreetMap) + Chart.js
- **Cơ sở dữ liệu:** MySQL 8.4 (chạy qua Docker Compose kèm Adminer), H2 in-memory cho kiểm thử tự động
- **Lưu trữ hình ảnh:** Lưu cục bộ mặc định (`/uploads/**`), sẵn sàng cấu hình biến môi trường cho Cloudinary
- **Đóng gói:** Multi-stage `Dockerfile` (Maven + Eclipse Temurin 21 JRE)

## 2. Kiến trúc thư mục

```text
src/main/java/com/prophub/
├── config/          # SecurityConfig, WebMvcConfig, PasswordConfig, DataSeeder, CustomUserDetails
├── controller/      # Home, Property, Auth, Profile, Favorite, Appointment, Report, Agent, Admin
├── dto/             # RegisterRequest, ProfileUpdateRequest, PropertyFormRequest, SearchCriteria...
├── entity/          # User, Category, Property, PropertyImage, Favorite, Appointment, Report
├── enums/           # Role, ListingType, PropertyStatus, AppointmentStatus, ReportStatus
├── exception/       # GlobalExceptionHandler, ResourceNotFoundException, AccessDeniedBusinessException
├── repository/      # Spring Data JPA Repositories & PropertySpecification
├── service/         # Business Logic Interfaces & Implementations
└── util/            # FileUploadUtil, FormatUtil
```

## 3. Hướng dẫn chạy dự án (Local)

### Bước 1: Khởi động MySQL 8 & Adminer bằng Docker Compose
```bash
docker compose up -d
```
- **MySQL 8:** `localhost:3306` (Database: `prophub`, User: `root`, Password mặc định: `prophub123`)
- **Adminer:** [http://localhost:8081](http://localhost:8081) (Server: `mysql`)

### Bước 2: Chạy ứng dụng Spring Boot (dùng Maven Wrapper)
Trên Windows (PowerShell):
```powershell
.\mvnw.cmd spring-boot:run
```
Trên macOS / Linux:
```bash
./mvnw spring-boot:run
```
Truy cập ứng dụng tại: **[http://localhost:8080](http://localhost:8080)**

### Bước 3: Chạy kiểm thử tự động (Unit & Integration Tests)
```powershell
.\mvnw.cmd clean test
```

## 4. Tài khoản mẫu (DataSeeder)

Khi khởi chạy lần đầu, hệ thống tự động tạo 3 tài khoản mẫu, 6 danh mục và 12 tin bất động sản (Hà Nội, TP.HCM, Đà Nẵng):

| Vai trò | Email | Mật khẩu mặc định | Quyền chính |
| :--- | :--- | :--- | :--- |
| **Admin** | `admin@prophub.vn` | `Nhom17@2026` | Dashboard thống kê, duyệt tin, quản lý user, danh mục, báo cáo |
| **Môi giới** | `agent@prophub.vn` | `Nhom17@2026` | Đăng tin kèm bản đồ chọn tọa độ, upload nhiều ảnh, quản lý lịch hẹn khách đặt |
| **Người dùng** | `user@prophub.vn` | `Nhom17@2026` | Tìm kiếm, lưu tin yêu thích, đặt lịch xem nhà, tính khoản vay, báo cáo tin vi phạm |

## 5. Biến môi trường cấu hình (Production / Deploy)

| Biến môi trường | Mặc định (Dev) | Mô tả |
| :--- | :--- | :--- |
| `DB_HOST` / `DB_PORT` / `DB_NAME` | `localhost` / `3306` / `prophub` | Kết nối MySQL |
| `DB_USERNAME` / `DB_PASSWORD` | `root` / `prophub123` | Tài khoản MySQL |
| `SEED_DEFAULT_PASSWORD` | `Nhom17@2026` | Mật khẩu tài khoản mẫu |
| `STORAGE_PROVIDER` | `local` | `local` hoặc `cloudinary` |
| `CLOUDINARY_CLOUD_NAME`, `CLOUDINARY_API_KEY`, `CLOUDINARY_API_SECRET` | *(trống)* | Thông tin API Cloudinary |
| `MAIL_ENABLED` | `false` | Đặt `true` để bật gửi email SMTP bất đồng bộ |
| `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `MAIL_FROM` | *(trống)* | Cấu hình SMTP Server |
| `REMEMBER_ME_KEY` | `prophub-dev-remember-me-secret-key` | Khóa ký cookie Remember-Me |

## 6. Triển khai Production (Google Cloud + Docker Compose + Tailscale Funnel)
```bash
cp .env.example .env
# Điền DB_PASSWORD, REMEMBER_ME_KEY và TS_AUTHKEY vào file .env
docker compose -f docker-compose.prod.yml up -d --build
```
