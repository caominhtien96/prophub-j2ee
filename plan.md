# KẾ HOẠCH TRIỂN KHAI DỰ ÁN: NỀN TẢNG TÌM KIẾM BẤT ĐỘNG SẢN (PROPHUB)

> **Tài liệu dành cho AI Agent (Antigravity):** Thực hiện lần lượt theo từng giai đoạn (Phase). Sau mỗi giai đoạn, kiểm tra biên dịch (`mvn clean compile` / `mvn test`), đảm bảo không có lỗi trước khi chuyển sang giai đoạn tiếp theo.

---

## 1. Tổng quan dự án & Công nghệ sử dụng

- **Mục tiêu:** Xây dựng ứng dụng Web tìm kiếm, đăng tin, kiểm duyệt và đặt lịch xem bất động sản phục vụ đồ án học phần *Phát triển ứng dụng với J2EE (Spring Boot)*.
- **Ngôn ngữ & Framework:** Java 17 (hoặc Java 21), Spring Boot 3.x.
- **Các module Spring:** Spring Web, Spring Data JPA, Spring Security, Spring Validation, Spring Mail, Thymeleaf.
- **Cơ sở dữ liệu:** MySQL 8.x (hoặc PostgreSQL 15+) kèm Docker Compose để chạy nhanh ở môi trường local.
- **Giao diện (Frontend):** Thymeleaf + Tailwind CSS (qua CDN hoặc build tool) + Alpine.js / Vanilla JS.
- **Bản đồ số:** Leaflet.js + OpenStreetMap (miễn phí, không cần API Key trả phí).
- **Lưu trữ hình ảnh:** Hỗ trợ upload lưu cục bộ (mặc định để dễ test) và cấu hình sẵn service tích hợp Cloudinary (khi có API key).
- **Đóng gói & Triển khai:** Docker (`Dockerfile`, `docker-compose.yml`).

---

## 2. Kiến trúc & Cấu trúc thư mục

Áp dụng mô hình Layered Architecture chuẩn Spring Boot:

```text
src/main/java/com/prophub/
├── config/          # SecurityConfig, WebMvcConfig, DataSeeder
├── controller/      # Web Controllers (Public, User, Agent, Admin)
├── dto/             # Request/Response DTOs, SearchCriteria
├── entity/          # JPA Entities
├── enums/           # Role, ListingType, PropertyStatus, AppointmentStatus
├── exception/       # GlobalExceptionHandler, Custom Exceptions
├── repository/      # Spring Data JPA Repositories & Specifications
├── service/         # Business Logic Interfaces & Implementations
└── util/            # FileUploadUtil, FormatUtil

src/main/resources/
├── static/          # css/, js/, images/, uploads/
├── templates/       # layout/, auth/, public/, agent/, admin/
└── application.yml  # Cấu hình ứng dụng
```

---

## 3. Thiết kế Cơ sở dữ liệu (Entities chính)

1. **`User`**: `id`, `fullName`, `email` (unique), `password`, `phone`, `avatarUrl`, `role` (`USER`, `AGENT`, `ADMIN`), `enabled`, `createdAt`.
2. **`Category`**: `id`, `name` (Căn hộ, Nhà phố, Đất nền, Biệt thự, Phòng trọ...), `slug`.
3. **`Property`**: `id`, `title`, `slug`, `description`, `price` (BigDecimal), `area` (Double), `bedrooms`, `bathrooms`, `address`, `city`, `district`, `ward`, `latitude`, `longitude`, `listingType` (`SALE`, `RENT`), `status` (`PENDING`, `APPROVED`, `REJECTED`, `SOLD`, `HIDDEN`), `legalStatus`, `viewsCount`, `createdAt`, `updatedAt`, `category_id` (FK), `owner_id` (FK -> User).
4. **`PropertyImage`**: `id`, `imageUrl`, `isPrimary`, `property_id` (FK).
5. **`Favorite`**: `id`, `user_id` (FK), `property_id` (FK), `createdAt` (Unique constraint trên `user_id` + `property_id`).
6. **`Appointment`**: `id`, `property_id` (FK), `buyer_id` (FK -> User), `appointmentTime`, `note`, `status` (`PENDING`, `CONFIRMED`, `CANCELLED`, `COMPLETED`), `createdAt`.
7. **`Report`**: `id`, `property_id` (FK), `reporter_id` (FK -> User), `reason`, `status` (`OPEN`, `RESOLVED`), `createdAt`.

---

## 4. Lộ trình triển khai chi tiết (Step-by-Step)

### Phase 1: Khởi tạo dự án & Hạ tầng
- [ ] Khởi tạo project Maven với Spring Boot 3.x và các dependency cần thiết (`web`, `data-jpa`, `security`, `thymeleaf`, `thymeleaf-extras-springsecurity6`, `validation`, `mail`, `mysql-connector-j`, `lombok`).
- [ ] Tạo tệp `docker-compose.yml` cấu hình database MySQL và Adminer/phpMyAdmin.
- [ ] Cấu hình `application.yml` (datasource, JPA `ddl-auto: update`, multipart file size limit, mail config).
- [ ] Thiết lập layout chung cho Thymeleaf (`layout/main.html`, `fragments/header.html`, `fragments/footer.html`).

### Phase 2: Entities, Repositories & Dữ liệu mẫu (Seed Data)
- [ ] Tạo đầy đủ các Enum và JPA Entity theo mục 3, thiết lập quan hệ `@ManyToOne`, `@OneToMany`, audit timestamps.
- [ ] Tạo các Repository kế thừa `JpaRepository` (riêng `PropertyRepository` kế thừa thêm `JpaSpecificationExecutor<Property>`).
- [ ] Viết `DataSeeder` (chạy qua `CommandLineRunner`) tự động tạo:
  - 3 tài khoản mẫu: Admin (`admin@prophub.vn`), Môi giới (`agent@prophub.vn`), Người dùng (`user@prophub.vn`).
  - Danh mục bất động sản cơ bản (Căn hộ, Nhà riêng, Đất nền, Văn phòng...).
  - 10–15 tin đăng bất động sản mẫu có tọa độ thực tế (Hà Nội, TP.HCM, Đà Nẵng) để hiển thị ngay trên trang chủ và bản đồ.

### Phase 3: Xác thực & Phân quyền (Spring Security)
- [ ] Cấu hình `SecurityFilterChain` với Form Login, Logout, Remember-Me và mã hóa mật khẩu bằng `BCryptPasswordEncoder`.
- [ ] Phân quyền đường dẫn:
  - Public: `/`, `/properties/**`, `/login`, `/register`, `/css/**`, `/js/**`, `/uploads/**`.
  - Authenticated (`USER`, `AGENT`, `ADMIN`): `/favorites/**`, `/appointments/**`, `/profile/**`.
  - Agent & Admin: `/agent/**` (quản lý tin đăng, duyệt lịch hẹn).
  - Admin only: `/admin/**` (kiểm duyệt tin, quản lý người dùng, thống kê).
- [ ] Xây dựng trang Đăng nhập (`/login`), Đăng ký (`/register`) có kiểm tra dữ liệu đầu vào (`@Valid`).

### Phase 4: Luồng Đăng tin, Upload ảnh & Kiểm duyệt
- [ ] Xây dựng `FileStorageService` xử lý upload nhiều ảnh cùng lúc cho một bất động sản, lưu đường dẫn vào `PropertyImage`.
- [ ] Xây dựng trang quản lý tin đăng cho Môi giới/Chủ nhà (`/agent/properties`):
  - Thêm mới tin đăng (có bản đồ Leaflet cho phép click chọn tọa độ `lat/lng`).
  - Chỉnh sửa, ẩn tin, hoặc đánh dấu `SOLD` (Đã giao dịch).
  - Tin mới tạo mặc định có trạng thái `PENDING` (Chờ duyệt).
- [ ] Xây dựng luồng kiểm duyệt cho Admin (`/admin/properties`):
  - Xem danh sách tin chờ duyệt, phê duyệt (`APPROVED`) hoặc từ chối (`REJECTED`).

### Phase 5: Tìm kiếm động, Phân trang & Bản đồ số
- [ ] Xây dựng `PropertySpecification` sử dụng `JpaSpecificationExecutor` hỗ trợ lọc kết hợp:
  - Từ khóa (tiêu đề, địa chỉ).
  - Hình thức (`SALE` / `RENT`), Loại hình (`Category`).
  - Khu vực (`city`, `district`).
  - Khoảng giá (`minPrice` - `maxPrice`), Khoảng diện tích (`minArea` - `maxArea`), Số phòng ngủ.
- [ ] Tích hợp phân trang (`Pageable`) và sắp xếp (Mới nhất, Giá tăng dần, Giá giảm dần).
- [ ] Trang chi tiết bất động sản (`/properties/{id}`):
  - Bộ sưu tập ảnh (carousel/gallery).
  - Thông tin chi tiết, thông tin người đăng.
  - Hiển thị vị trí ghim trên bản đồ Leaflet.
  - Tự động tăng `viewsCount` khi người dùng xem chi tiết.

### Phase 6: Tính năng tương tác & Điểm nhấn kỹ thuật
- [ ] **Danh sách yêu thích:** Nút lưu/bỏ lưu tin (AJAX hoặc form submit) và trang xem danh sách đã lưu (`/favorites`).
- [ ] **Đặt lịch xem nhà:** Form đặt lịch tại trang chi tiết; trang quản lý lịch hẹn cho người mua (`/appointments`) và cho người đăng tin (`/agent/appointments` để xác nhận/hủy).
- [ ] **Công cụ tính khoản vay mua nhà:** Widget tính tiền trả góp hàng tháng ngay trên trang chi tiết bất động sản (JavaScript thuần).
- [ ] **Báo cáo tin vi phạm:** Cho phép người dùng báo cáo tin ảo/sai sự thật để Admin xử lý.
- [ ] **Thông báo Email (tùy chọn cấu hình):** Gửi email qua `JavaMailSender` (chạy `@Async`) khi tin được duyệt hoặc có lịch hẹn mới.

### Phase 7: Trang Quản trị & Thống kê (Admin Dashboard)
- [ ] Xây dựng Dashboard (`/admin/dashboard`) hiển thị các thẻ thống kê: Tổng số tin đăng, Tin chờ duyệt, Tổng số người dùng, Tổng lịch hẹn.
- [ ] Tích hợp Chart.js vẽ biểu đồ số lượng tin đăng theo danh mục và theo trạng thái.
- [ ] Chức năng quản lý người dùng (khóa/mở khóa tài khoản) và quản lý danh mục bất động sản.

### Phase 8: Hoàn thiện, Kiểm thử & Đóng gói triển khai
- [ ] Xây dựng `GlobalExceptionHandler` xử lý các trang lỗi `403`, `404`, `500` thân thiện.
- [ ] Kiểm tra giao diện Responsive trên cả máy tính và điện thoại.
- [ ] Viết `Dockerfile` (multi-stage build với Maven & Eclipse Temurin JRE) để sẵn sàng deploy lên Render / Railway / VPS.
- [ ] Cập nhật `README.md` hướng dẫn chi tiết cách chạy dự án, thông tin tài khoản mẫu và kiến trúc hệ thống.

---

## 5. Quy tắc phát triển cho Agent

1. **Tách biệt DTO và Entity:** Không truyền trực tiếp Entity vào Form Binding của Controller cho các thao tác tạo/sửa nhạy cảm; luôn dùng DTO kèm Jakarta Bean Validation (`@NotBlank`, `@Min`, `@Email`...).
2. **Bảo mật dữ liệu:** Luôn kiểm tra quyền sở hữu (Ownership) ở tầng Service trước khi cho phép sửa/xóa tin đăng hoặc xác nhận lịch hẹn.
3. **Giao diện sạch sẽ, hiện đại:** Sử dụng bảng màu chuyên nghiệp cho bất động sản (Xanh navy/Slate kết hợp điểm nhấn Xanh ngọc hoặc Cam đất), bố cục thẻ (Card) rõ ràng, có trạng thái trống (Empty state) khi không tìm thấy kết quả.
4. **Không hardcode mật khẩu/API key:** Đọc thông tin nhạy cảm từ biến môi trường (`${DB_PASSWORD}`, `${MAIL_PASSWORD}`) kèm giá trị mặc định cho môi trường dev.