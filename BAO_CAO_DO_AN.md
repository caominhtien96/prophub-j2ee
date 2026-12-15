<div align="center">

**TRƯỜNG ĐẠI HỌC CÔNG NGHỆ TP. HCM**  
**[CẬP NHẬT TÊN KHOA]**

---

# BÁO CÁO ĐỒ ÁN MÔN HỌC

### HỌC PHẦN: PHÁT TRIỂN ỨNG DỤNG VỚI J2EE

## ĐỀ TÀI:
# XÂY DỰNG NỀN TẢNG TÌM KIẾM, ĐĂNG TIN VÀ ĐẶT LỊCH XEM BẤT ĐỘNG SẢN PROPHUB

---

**Giảng viên hướng dẫn:** `[Cập nhật họ tên Giảng viên hướng dẫn]`  
**Lớp:** `24TXTHG1`  
**Nhóm thực hiện:** Nhóm 17

| STT | Họ và tên | Mã số sinh viên | Vai trò |
| :-: | :--- | :-: | :--- |
| 1 | **Cao Minh Tiến** | `2410060294` | Nhóm trưởng |
| 2 | **Nguyễn Tuấn Kiệt** | `2410060260` | Thành viên |
| 3 | **Lê Hoàng Huy** | `2410060274` | Thành viên |
| 4 | **Lê Minh Đạt** | `2410060273` | Thành viên |
| 5 | **Võ Xuân Hải** | `2410060259` | Thành viên |

*TP. Hồ Chí Minh, năm 2026*

</div>

---

## THÔNG TIN KỸ THUẬT VÀ TRUY CẬP SẢN PHẨM

| Hạng mục | Thông tin chi tiết |
| :--- | :--- |
| **Tên sản phẩm** | PropHub — Nền tảng tìm kiếm, đăng tin và đặt lịch xem bất động sản |
| **Kho mã nguồn (GitHub)** | [https://github.com/caominhtien96/prophub-j2ee](https://github.com/caominhtien96/prophub-j2ee) |
| **Website trực tuyến** | [https://prophub.tail3d1b90.ts.net](https://prophub.tail3d1b90.ts.net) *(Triển khai thực tế trên Google Cloud Compute Engine + Docker Compose + Tailscale Funnel HTTPS)* |
| **Công nghệ cốt lõi** | Java 21, Spring Boot 3.4.5, Spring Data JPA, Spring Security 6, Thymeleaf, Tailwind CSS, Leaflet.js, Chart.js, MySQL 8.4, Docker, Tailscale Funnel |
| **Môi trường chạy cục bộ** | Ứng dụng Web: `http://localhost:8080` \| Adminer (Quản trị MySQL): `http://localhost:8081` |

### Bảng tài khoản đăng nhập thử nghiệm (DataSeeder tự động khởi tạo)

| Vai trò | Email đăng nhập | Mật khẩu | Phạm vi kiểm thử |
| :--- | :--- | :--- | :--- |
| **Quản trị viên (`ADMIN`)** | `admin@prophub.vn` | `Nhom17@2026` | Dashboard thống kê Chart.js, kiểm duyệt tin đăng, khóa/mở khóa tài khoản, quản lý danh mục, xử lý báo cáo vi phạm |
| **Môi giới (`AGENT`)** | `agent@prophub.vn` | `Nhom17@2026` | Đăng tin mới kèm ảnh & chọn tọa độ bản đồ, chỉnh sửa/ẩn/đánh dấu đã giao dịch, xác nhận/hủy lịch hẹn khách đặt |
| **Người tìm nhà (`USER`)** | `user@prophub.vn` | `Nhom17@2026` | Tìm kiếm & lọc đa điều kiện, lưu danh sách yêu thích, đặt lịch xem nhà, tính khoản vay mua nhà, báo cáo tin vi phạm |

---

## LỜI CẢM ƠN

Nhóm thực hiện xin gửi lời cảm ơn chân thành đến `[Cập nhật họ tên Giảng viên hướng dẫn]` đã tận tình giảng dạy, truyền đạt kiến thức nền tảng và định hướng kiến trúc hệ thống trong suốt học phần **Phát triển ứng dụng với J2EE**. Những kiến thức về Spring Boot, Spring Data JPA, Spring Security và thiết kế ứng dụng web phân tầng đã giúp nhóm hoàn thiện đồ án **PropHub** một cách bài bản và thực tế.

Nhóm cũng xin cảm ơn các thành viên trong nhóm đã phối hợp nghiêm túc, chủ động trao đổi và hỗ trợ lẫn nhau trong các giai đoạn phân tích, lập trình, kiểm thử và hoàn thiện tài liệu. Do thời gian và kinh nghiệm thực tế còn hạn chế, sản phẩm khó tránh khỏi thiếu sót; nhóm rất mong nhận được ý kiến đóng góp từ giảng viên để tiếp tục cải thiện trong tương lai.

---

## MỤC LỤC

- [THÔNG TIN KỸ THUẬT VÀ TRUY CẬP SẢN PHẨM](#thông-tin-kỹ-thuật-và-truy-cập-sản-phẩm)
- [LỜI CẢM ƠN](#lời-cảm-ơn)
- [DANH MỤC HÌNH VẼ](#danh-mục-hình-vẽ)
- [DANH MỤC BẢNG BIỂU](#danh-mục-bảng-biểu)
- [CHƯƠNG 1. TỔNG QUAN VỀ ĐỀ TÀI VÀ CƠ SỞ LÝ THUYẾT](#chương-1-tổng-quan-về-đề-tài-và-cơ-sở-lý-thuyết)
  - [1.1. Đặt vấn đề và lý do chọn đề tài](#11-đặt-vấn-đề-và-lý-do-chọn-đề-tài)
  - [1.2. Mục tiêu và phạm vi thực hiện](#12-mục-tiêu-và-phạm-vi-thực-hiện)
  - [1.3. Cơ sở lý thuyết và công nghệ sử dụng](#13-cơ-sở-lý-thuyết-và-công-nghệ-sử-dụng)
- [CHƯƠNG 2. PHÂN TÍCH YÊU CẦU HỆ THỐNG](#chương-2-phân-tích-yêu-cầu-hệ-thống)
  - [2.1. Xác định các tác nhân tham gia hệ thống](#21-xác-định-các-tác-nhân-tham-gia-hệ-thống)
  - [2.2. Phân tích yêu cầu chức năng](#22-phân-tích-yêu-cầu-chức-năng)
  - [2.3. Phân tích yêu cầu phi chức năng](#23-phân-tích-yêu-cầu-phi-chức-năng)
  - [2.4. Mô hình hóa chức năng bằng sơ đồ Use Case](#24-mô-hình-hóa-chức-năng-bằng-sơ-đồ-use-case)
- [CHƯƠNG 3. THIẾT KẾ HỆ THỐNG](#chương-3-thiết-kế-hệ-thống)
  - [3.1. Thiết kế kiến trúc tổng thể](#31-thiết-kế-kiến-trúc-tổng-thể)
  - [3.2. Thiết kế cơ sở dữ liệu](#32-thiết-kế-cơ-sở-dữ-liệu)
  - [3.3. Thiết kế luồng xử lý và biểu đồ hành vi](#33-thiết-kế-luồng-xử-lý-và-biểu-đồ-hành-vi)
  - [3.4. Thiết kế giao diện người dùng](#34-thiết-kế-giao-diện-người-dùng)
- [CHƯƠNG 4. CÀI ĐẶT VÀ TRIỂN KHAI HỆ THỐNG](#chương-4-cài-đặt-và-triển-khai-hệ-thống)
  - [4.1. Tổ chức cấu trúc thư mục mã nguồn](#41-tổ-chức-cấu-trúc-thư-mục-mã-nguồn)
  - [4.2. Cài đặt các xử lý kỹ thuật nổi bật](#42-cài-đặt-các-xử-lý-kỹ-thuật-nổi-bật)
  - [4.3. Hướng dẫn cài đặt môi trường và chạy cục bộ](#43-hướng-dẫn-cài-đặt-môi-trường-và-chạy-cục-bộ)
  - [4.4. Quy trình triển khai ứng dụng trực tuyến](#44-quy-trình-triển-khai-ứng-dụng-trực-tuyến)
- [CHƯƠNG 5. KIỂM THỬ VÀ KẾT QUẢ THỰC HIỆN](#chương-5-kiểm-thử-và-kết-quả-thực-hiện)
  - [5.1. Kịch bản và kết quả kiểm thử hệ thống](#51-kịch-bản-và-kết-quả-kiểm-thử-hệ-thống)
  - [5.2. Kết quả giao diện và minh họa chức năng](#52-kết-quả-giao-diện-và-minh-họa-chức-năng)
  - [5.3. Phân công công việc và đánh giá đóng góp nhóm](#53-phân-công-công-việc-và-đánh-giá-đóng-góp-nhóm)
- [CHƯƠNG 6. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN](#chương-6-kết-luận-và-hướng-phát-triển)
  - [6.1. Đánh giá kết quả đạt được](#61-đánh-giá-kết-quả-đạt-được)
  - [6.2. Những hạn chế còn tồn tại](#62-những-hạn-chế-còn-tồn-tại)
  - [6.3. Hướng phát triển trong tương lai](#63-hướng-phát-triển-trong-tương-lai)
- [TÀI LIỆU THAM KHẢO](#tài-liệu-tham-khảo)

---

## DANH MỤC HÌNH VẼ

- **Hình 2.1:** Sơ đồ Use Case tổng quát hệ thống PropHub
- **Hình 2.2:** Sơ đồ Use Case phân rã — Phân hệ Quản lý tin đăng & Lịch hẹn
- **Hình 2.3:** Sơ đồ Use Case phân rã — Phân hệ Quản trị & Kiểm duyệt
- **Hình 3.1:** Sơ đồ kiến trúc tổng thể và luồng xử lý yêu cầu của PropHub
- **Hình 3.2:** Sơ đồ thực thể quan hệ (ERD) cơ sở dữ liệu PropHub
- **Hình 3.3:** Biểu đồ tuần tự — Luồng tìm kiếm, lọc đa điều kiện và phân trang
- **Hình 3.4:** Biểu đồ tuần tự — Luồng đặt lịch xem nhà và gửi email thông báo bất đồng bộ
- **Hình 3.5:** Biểu đồ trạng thái / hoạt động — Vòng đời trạng thái của tin đăng bất động sản
- **Hình 3.6:** Sơ đồ cấu trúc trang (Sitemap) của ứng dụng PropHub
- **Hình 5.1 – Hình 5.10:** Loạt ảnh chụp màn hình minh họa các chức năng thực tế của hệ thống

## DANH MỤC BẢNG BIỂU

- **Bảng 1.1:** Tổng hợp công nghệ sử dụng và vai trò thực tế trong dự án
- **Bảng 2.1 – Bảng 2.5:** Đặc tả chi tiết 5 Use Case cốt lõi
- **Bảng 3.1 – Bảng 3.7:** Mô tả cấu trúc 7 bảng cơ sở dữ liệu (`users`, `categories`, `properties`, `property_images`, `favorites`, `appointments`, `reports`)
- **Bảng 4.1:** Vai trò các gói mã nguồn trong kiến trúc phân tầng
- **Bảng 4.2:** Bảng biến môi trường cấu hình khi triển khai thực tế
- **Bảng 5.1:** Bảng kịch bản và kết quả kiểm thử hệ thống (Test Cases)
- **Bảng 5.2:** Bảng phân công công việc và đánh giá tỷ lệ đóng góp của các thành viên

---

# CHƯƠNG 1. TỔNG QUAN VỀ ĐỀ TÀI VÀ CƠ SỞ LÝ THUYẾT

## 1.1. Đặt vấn đề và lý do chọn đề tài

Thị trường mua bán và cho thuê bất động sản tại Việt Nam (đặc biệt tại các đô thị lớn như Hà Nội, TP. Hồ Chí Minh, Đà Nẵng) luôn có nhu cầu tra cứu thông tin rất lớn. Tuy nhiên, người tìm nhà hiện nay thường gặp nhiều trở ngại khi tiếp cận thông tin qua mạng xã hội hoặc các trang rao vặt truyền thống:

1. **Thông tin thiếu kiểm duyệt và dễ bị nhiễu:** Tin ảo, sai lệch mức giá hoặc tin đã bán/đã cho thuê nhưng không được cập nhật khiến người mua mất nhiều thời gian liên hệ.
2. **Thiếu công cụ lọc chuyên sâu và trực quan hóa vị trí:** Nhiều nền tảng chỉ cho phép tìm kiếm theo từ khóa đơn giản, chưa hỗ trợ lọc kết hợp đồng thời theo hình thức giao dịch, loại hình, tỉnh/quận, khoảng giá, diện tích, số phòng ngủ và xem trực tiếp vị trí trên bản đồ số.
3. **Quy trình đặt lịch xem nhà rời rạc:** Việc hẹn xem bất động sản chủ yếu diễn ra qua tin nhắn hoặc điện thoại rời rạc, khó theo dõi trạng thái xác nhận lịch hẹn cho cả khách hàng lẫn môi giới.

Từ thực tiễn đó, nhóm lựa chọn đề tài **“Xây dựng nền tảng tìm kiếm, đăng tin và đặt lịch xem bất động sản PropHub”** bằng hệ sinh thái **Java Spring Boot (J2EE)** nhằm xây dựng một ứng dụng web hoàn chỉnh, tập trung vào 3 giá trị cốt lõi: **lọc thông minh kết hợp bản đồ số**, **quy trình kiểm duyệt tin chặt chẽ**, và **đặt lịch xem nhà có theo dõi trạng thái**.

## 1.2. Mục tiêu và phạm vi thực hiện

### Mục tiêu đề tài
- Xây dựng ứng dụng web theo kiến trúc phân tầng chuẩn Spring Boot (Controller – Service – Repository – Entity/DTO), tách biệt dữ liệu hiển thị và thực thể CSDL.
- Đáp ứng trọn vẹn quy trình nghiệp vụ thực tế cho 3 nhóm người dùng có tài khoản (`USER`, `AGENT`, `ADMIN`) cùng khách vãng lai.
- Tích hợp các điểm nhấn kỹ thuật phù hợp với học phần J2EE: bộ lọc động `JpaSpecificationExecutor`, bảo mật `Spring Security 6`, upload nhiều ảnh, bản đồ Leaflet.js, công cụ tính khoản vay mua nhà, gửi email bất đồng bộ `@Async` và biểu đồ thống kê Chart.js.

### Phạm vi thực hiện
- **Trong phạm vi đồ án:**
  - Tra cứu, lọc đa điều kiện, sắp xếp, phân trang và xem vị trí bất động sản trên bản đồ số.
  - Quản lý tài khoản, xác thực, phân quyền theo vai trò và kiểm tra quyền sở hữu dữ liệu (Ownership).
  - Đăng tin bất động sản (upload nhiều ảnh, ghim tọa độ trên bản đồ), cập nhật trạng thái (`HIDDEN`, `SOLD`), kiểm duyệt tin (`APPROVED`, `REJECTED`).
  - Lưu tin yêu thích, đặt lịch xem nhà, quản lý lịch hẹn, báo cáo tin vi phạm và thống kê quản trị.
- **Ngoài phạm vi đồ án (để đảm bảo tính khả thi trong khuôn khổ học phần):**
  - Không tích hợp cổng thanh toán trực tuyến (VNPay/MoMo/Stripe) cho các gói tin VIP.
  - Không triển khai ký hợp đồng đặt cọc/mua bán điện tử hay xác thực định danh eKYC.
  - Không xây dựng hệ thống nhắn tin thời gian thực (chat live) giữa người mua và môi giới.

## 1.3. Cơ sở lý thuyết và công nghệ sử dụng

**Bảng 1.1:** Tổng hợp công nghệ sử dụng và vai trò thực tế trong dự án PropHub.

| Công nghệ / Thư viện | Phiên bản | Vai trò thực tế trong dự án |
| :--- | :--- | :--- |
| **Java & Spring Boot** | JDK 21 / Boot 3.4.5 | Nền tảng backend chính, quản lý vòng đời Bean, cấu hình tự động và đóng gói ứng dụng thành file JAR độc lập |
| **Spring Web (MVC)** | 3.4.5 | Tiếp nhận yêu cầu HTTP, điều phối Controller, xử lý upload multipart và gắn kết dữ liệu sang tầng giao diện |
| **Spring Data JPA & Hibernate** | 3.4.5 / 6.6 | Ánh xạ hướng đối tượng (ORM), truy vấn quan hệ với `@EntityGraph` tránh `LazyInitializationException`, xây dựng bộ lọc động bằng `JpaSpecificationExecutor` |
| **Spring Security 6** | 3.4.5 | Xác thực Form Login, Remember-Me, mã hóa mật khẩu `BCryptPasswordEncoder` và phân quyền đường dẫn theo vai trò `USER`, `AGENT`, `ADMIN` |
| **Spring Validation** | Jakarta Validation | Kiểm tra tính hợp lệ của dữ liệu đầu vào trên các lớp DTO (`@NotBlank`, `@Email`, `@DecimalMin`, `@Future`...) |
| **MySQL 8.4 & Docker Compose** | MySQL 8.4 + Adminer | Hệ quản trị CSDL quan hệ lưu trữ bền vững dữ liệu người dùng, tin đăng, ảnh, yêu thích, lịch hẹn và báo cáo; chạy nhanh ở local kèm giao diện Adminer |
| **Thymeleaf + Tailwind CSS + Alpine.js** | Thymeleaf 3 / Tailwind CDN | Kết xuất giao diện phía server (SSR), tạo bố cục responsive sạch sẽ bằng Tailwind CSS và tương tác nhẹ (gallery ảnh, modal, dropdown, bật/tắt bản đồ) bằng Alpine.js |
| **Leaflet.js + OpenStreetMap** | 1.9.4 | Thư viện bản đồ số mã nguồn mở miễn phí, không cần API Key trả phí; dùng để ghim vị trí tin đăng và cho phép môi giới click chọn tọa độ `lat/lng` |
| **Chart.js** | 4.4.3 | Vẽ biểu đồ cột và biểu đồ tròn thống kê số lượng tin đăng theo danh mục và trạng thái trên Admin Dashboard |
| **Local Storage & Cloudinary (dự phòng)** | Spring Multipart | Mặc định lưu ảnh cục bộ tại thư mục `uploads/` và phục vụ qua `/uploads/**`; cấu hình sẵn `CloudinaryFileStorageService` chuyển đổi qua biến môi trường `STORAGE_PROVIDER=cloudinary` |
| **Spring Mail (`@Async`)** | 3.4.5 | Gửi email thông báo bất đồng bộ khi Admin duyệt/từ chối tin hoặc khi có lịch hẹn xem nhà mới/được xác nhận |

---

# CHƯƠNG 2. PHÂN TÍCH YÊU CẦU HỆ THỐNG

## 2.1. Xác định các tác nhân tham gia hệ thống

1. **Khách vãng lai (Guest — chưa đăng nhập):** Có quyền xem trang chủ, bản đồ bất động sản, tìm kiếm/lọc đa điều kiện, xem chi tiết các tin đã được duyệt (`APPROVED`), sử dụng công cụ tính khoản vay mua nhà, đăng ký tài khoản mới hoặc đăng nhập.
2. **Người tìm nhà (`USER`):** Kế thừa toàn bộ quyền của khách vãng lai, đồng thời có thể quản lý hồ sơ cá nhân, lưu/bỏ lưu bất động sản yêu thích, đặt lịch xem nhà, theo dõi/hủy lịch hẹn của bản thân và gửi báo cáo tin vi phạm.
3. **Môi giới / Chủ nhà (`AGENT`):** Kế thừa quyền của `USER`, đồng thời được truy cập phân hệ `/agent/**` để đăng tin mới kèm nhiều hình ảnh và tọa độ bản đồ, chỉnh sửa, ẩn tin, đánh dấu đã giao dịch (`SOLD`), xóa tin của mình và xác nhận/hoàn thành/hủy các lịch hẹn do khách đặt.
4. **Quản trị viên (`ADMIN`):** Có toàn quyền vận hành hệ thống tại phân hệ `/admin/**`, bao gồm xem Dashboard thống kê biểu đồ, kiểm duyệt tin đăng (`APPROVED`/`REJECTED`), khóa/mở khóa tài khoản người dùng, quản lý danh mục bất động sản và xử lý báo cáo vi phạm.

## 2.2. Phân tích yêu cầu chức năng

### Nhóm chức năng của Khách vãng lai & Người tìm nhà (`USER`)
- **Tìm kiếm & lọc đa điều kiện:** Lọc kết hợp theo từ khóa (tiêu đề, địa chỉ, quận, tỉnh), hình thức (`SALE`/`RENT`), danh mục, tỉnh/thành phố, quận/huyện, khoảng giá (`minPrice`–`maxPrice`), diện tích (`minArea`–`maxArea`), số phòng ngủ tối thiểu; hỗ trợ sắp xếp (mới nhất, giá tăng/giảm, diện tích lớn nhất, xem nhiều nhất) và phân trang.
- **Xem chi tiết & bản đồ số:** Xem bộ sưu tập nhiều ảnh, thông số giá/m², pháp lý, thông tin liên hệ môi giới, vị trí ghim trên bản đồ Leaflet; hệ thống tự động tăng `viewsCount`.
- **Công cụ ước tính khoản vay mua nhà:** Tính toán tức thì số tiền vay, tiền trả góp hàng tháng và tổng lãi dự kiến dựa trên tỷ lệ vay, kỳ hạn và lãi suất.
- **Danh sách yêu thích:** Nút lưu/bỏ lưu tin (có ràng buộc duy nhất `user_id + property_id`) và trang quản lý `/favorites`.
- **Đặt lịch xem nhà:** Chọn ngày giờ tương lai kèm ghi chú tại trang chi tiết; theo dõi trạng thái (`PENDING`, `CONFIRMED`, `COMPLETED`, `CANCELLED`) và hủy lịch tại `/appointments`.
- **Báo cáo tin vi phạm:** Gửi lý do phản ánh tin ảo/sai sự thật để Admin xử lý.

### Nhóm chức năng của Môi giới / Chủ nhà (`AGENT`)
- **Quản lý tin đăng (`/agent/properties`):** Tạo tin mới (mặc định trạng thái `PENDING`), tải lên nhiều ảnh cùng lúc, chọn vị trí `latitude/longitude` bằng thao tác click trên bản đồ Leaflet.
- **Cập nhật vòng đời tin:** Chỉnh sửa nội dung/ảnh, xóa ảnh cũ, ẩn tin (`HIDDEN`), đăng lại (`PENDING`), hoặc đánh dấu đã giao dịch (`SOLD`). Hệ thống kiểm tra nghiêm ngặt quyền sở hữu trước mọi thao tác.
- **Quản lý lịch hẹn khách đặt (`/agent/appointments`):** Xem danh sách khách hẹn xem các bất động sản của mình, thực hiện xác nhận (`CONFIRMED`), hoàn thành (`COMPLETED`) hoặc hủy (`CANCELLED`).

### Nhóm chức năng của Quản trị viên (`ADMIN`)
- **Dashboard thống kê (`/admin/dashboard`):** Hiển thị các thẻ KPI (tổng tin đăng, tin chờ duyệt, tổng người dùng, tổng lịch hẹn, báo cáo đang mở) và 2 biểu đồ Chart.js (theo danh mục và theo trạng thái).
- **Kiểm duyệt tin đăng (`/admin/properties`):** Lọc tin theo trạng thái, phê duyệt (`APPROVED`) hoặc từ chối (`REJECTED`) kèm gửi email thông báo cho người đăng.
- **Quản lý người dùng (`/admin/users`):** Xem danh sách tài khoản, khóa hoặc mở khóa tài khoản (chặn thao tác tự khóa chính mình).
- **Quản lý danh mục (`/admin/categories`):** Thêm mới danh mục (tự sinh slug) và xóa danh mục khi không còn tin đăng tham chiếu.
- **Xử lý báo cáo vi phạm (`/admin/reports`):** Xem chi tiết tin bị báo cáo và đánh dấu đã xử lý (`RESOLVED`).

## 2.3. Phân tích yêu cầu phi chức năng

- **Bảo mật & Toàn vẹn dữ liệu:** Mật khẩu người dùng được băm một chiều bằng `BCryptPasswordEncoder`; bảo vệ CSRF mặc định của Spring Security trên mọi form POST; phân quyền nghiêm ngặt theo URL và kiểm tra quyền sở hữu (`verifyOwnership`) ở tầng Service; không hardcode mật khẩu/API key trong mã nguồn (đọc từ biến môi trường).
- **Hiệu năng & Trải nghiệm truy vấn:** Tắt `spring.jpa.open-in-view` để tránh giữ kết nối CSDL lâu, kết hợp `@EntityGraph` để nạp quan hệ hiệu quả và đánh chỉ mục (`@Index`) trên các cột thường lọc (`status`, `city`, `listingType`). Phân trang dữ liệu giúp thời gian phản hồi nhanh ngay cả khi số lượng tin tăng cao.
- **Tính tương thích giao diện (Responsive):** Giao diện xây dựng bằng hệ thống lưới linh hoạt của Tailwind CSS, hiển thị rõ ràng trên cả màn hình máy tính lẫn điện thoại di động (có menu thu gọn mobile).
- **Khả năng vận hành & Sao lưu:** CSDL MySQL chạy trên Docker Volume (`prophub_mysql_data`) giúp dữ liệu bền vững khi khởi động lại container và dễ dàng sao lưu/phục hồi.

## 2.4. Mô hình hóa chức năng bằng sơ đồ Use Case

### Hình 2.1: Sơ đồ Use Case tổng quát hệ thống PropHub

```mermaid
flowchart LR
    Guest([Khách vãng lai])
    User([Người tìm nhà - USER])
    Agent([Môi giới - AGENT])
    Admin([Quản trị viên - ADMIN])

    subgraph PropHub["Hệ thống PropHub"]
        UC1["Tìm kiếm, lọc & xem bản đồ BĐS"]
        UC2["Xem chi tiết & Tính khoản vay"]
        UC3["Đăng ký / Đăng nhập / Hồ sơ"]
        UC4["Lưu tin yêu thích"]
        UC5["Đặt & Hủy lịch xem nhà"]
        UC6["Báo cáo tin vi phạm"]
        UC7["Đăng, sửa, ẩn & đánh dấu SOLD tin đăng"]
        UC8["Xác nhận / Hủy lịch hẹn khách đặt"]
        UC9["Kiểm duyệt tin đăng (Duyệt/Từ chối)"]
        UC10["Quản lý người dùng, danh mục & báo cáo"]
        UC11["Xem Dashboard thống kê"]
    end

    Guest --> UC1
    Guest --> UC2
    Guest --> UC3

    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6

    Agent --> UC7
    Agent --> UC8
    Agent --> UC3

    Admin --> UC9
    Admin --> UC10
    Admin --> UC11
```

### Hình 2.2: Sơ đồ Use Case phân rã — Phân hệ Quản lý tin đăng & Lịch hẹn

```mermaid
flowchart LR
    Agent([Môi giới - AGENT])
    User([Người tìm nhà - USER])

    subgraph ListingSub["Phân hệ Tin đăng & Lịch hẹn"]
        A1["Tạo tin mới + Upload nhiều ảnh"]
        A2["Chọn tọa độ trên bản đồ Leaflet"]
        A3["Chỉnh sửa tin & xóa ảnh cũ"]
        A4["Cập nhật trạng thái (HIDDEN / SOLD / PENDING)"]
        A5["Đặt lịch hẹn xem nhà"]
        A6["Xác nhận / Hoàn thành / Hủy lịch hẹn"]
        A7["Gửi email thông báo tự động"]
    end

    Agent --> A1
    A1 -.->|include| A2
    Agent --> A3
    Agent --> A4
    User --> A5
    A5 -.->|extend| A7
    Agent --> A6
    A6 -.->|extend| A7
```

### Hình 2.3: Sơ đồ Use Case phân rã — Phân hệ Quản trị & Kiểm duyệt

```mermaid
flowchart LR
    Admin([Quản trị viên - ADMIN])

    subgraph AdminSub["Phân hệ Quản trị hệ thống"]
        AD1["Xem KPI & Biểu đồ Chart.js"]
        AD2["Lọc danh sách tin theo trạng thái"]
        AD3["Phê duyệt tin (APPROVED)"]
        AD4["Từ chối tin (REJECTED)"]
        AD5["Khóa / Mở khóa tài khoản người dùng"]
        AD6["Thêm / Xóa danh mục BĐS"]
        AD7["Xem & đánh dấu xử lý báo cáo vi phạm"]
    end

    Admin --> AD1
    Admin --> AD2
    AD2 --> AD3
    AD2 --> AD4
    Admin --> AD5
    Admin --> AD6
    Admin --> AD7
```

### Bảng đặc tả chi tiết 5 Use Case cốt lõi

#### Bảng 2.1: Đặc tả Use Case — Đăng ký và Đăng nhập tài khoản
| Hạng mục | Nội dung |
| :--- | :--- |
| **Tác nhân** | Khách vãng lai |
| **Điều kiện tiên quyết** | Người dùng chưa đăng nhập vào hệ thống |
| **Luồng sự kiện chính** | 1. Người dùng truy cập `/register`, nhập họ tên, email, SĐT, vai trò (`USER` hoặc `AGENT`), mật khẩu và xác nhận mật khẩu.<br>2. Hệ thống kiểm tra hợp lệ (`@Valid`), kiểm tra trùng email, mã hóa mật khẩu bằng BCrypt và lưu vào bảng `users`.<br>3. Hệ thống chuyển hướng sang `/login`, người dùng nhập email & mật khẩu (có thể chọn Remember-Me) và được xác thực qua `CustomUserDetailsService`. |
| **Luồng ngoại lệ** | - Email đã tồn tại hoặc mật khẩu xác nhận không khớp: hiển thị thông báo lỗi ngay trên form đăng ký.<br>- Sai email/mật khẩu hoặc tài khoản bị khóa (`enabled = false`): chuyển về `/login?error=true` kèm cảnh báo. |
| **Kết quả sau thực hiện** | Tài khoản được lưu an toàn trong CSDL; phiên làm việc được cấp quyền đúng vai trò. |

#### Bảng 2.2: Đặc tả Use Case — Tìm kiếm và Lọc bất động sản
| Hạng mục | Nội dung |
| :--- | :--- |
| **Tác nhân** | Khách vãng lai, `USER`, `AGENT`, `ADMIN` |
| **Điều kiện tiên quyết** | Hệ thống có dữ liệu tin đăng ở trạng thái `APPROVED` |
| **Luồng sự kiện chính** | 1. Người dùng nhập các tiêu chí lọc (từ khóa, hình thức, danh mục, tỉnh/thành, quận/huyện, khoảng giá, diện tích, phòng ngủ, kiểu sắp xếp) tại `/` hoặc `/properties`.<br>2. `PropertyController` gắn tham số vào `SearchCriteria`, gọi `PropertyService.searchApproved()`.<br>3. `PropertySpecification` xây dựng truy vấn động Criteria API kết hợp `Pageable` và trả về danh sách kết quả cùng tọa độ ghim bản đồ. |
| **Luồng ngoại lệ** | Không có tin nào thỏa mãn bộ lọc: giao diện hiển thị trạng thái trống (Empty State) và nút đặt lại bộ lọc. |
| **Kết quả sau thực hiện** | Danh sách bất động sản được lọc, sắp xếp, phân trang chính xác và hiển thị trực quan trên bản đồ Leaflet. |

#### Bảng 2.3: Đặc tả Use Case — Đăng tin bất động sản mới
| Hạng mục | Nội dung |
| :--- | :--- |
| **Tác nhân** | Môi giới (`AGENT`) hoặc Quản trị viên (`ADMIN`) |
| **Điều kiện tiên quyết** | Người dùng đã đăng nhập với vai trò `AGENT` hoặc `ADMIN` |
| **Luồng sự kiện chính** | 1. Người dùng mở `/agent/properties/new`, điền thông tin tin đăng (`PropertyFormRequest`).<br>2. Người dùng nhấp lên bản đồ Leaflet để điền tự động `latitude`/`longitude` và chọn nhiều ảnh tải lên.<br>3. `PropertyService.create()` kiểm tra định dạng ảnh qua `FileUploadUtil`, lưu tệp qua `FileStorageService`, sinh slug duy nhất và lưu tin với trạng thái mặc định `PENDING`. |
| **Luồng ngoại lệ** | - Dữ liệu thiếu hoặc sai ràng buộc `@Valid`: giữ nguyên form và hiển thị lỗi từng trường.<br>- Ảnh tải lên sai định dạng hoặc vượt quá 10MB: báo lỗi hợp lệ cho người dùng. |
| **Kết quả sau thực hiện** | Tin đăng mới và các bản ghi `PropertyImage` được lưu vào CSDL ở trạng thái Chờ duyệt (`PENDING`). |

#### Bảng 2.4: Đặc tả Use Case — Đặt lịch hẹn xem nhà
| Hạng mục | Nội dung |
| :--- | :--- |
| **Tác nhân** | Người tìm nhà (`USER`), Môi giới (`AGENT`) |
| **Điều kiện tiên quyết** | Người dùng đã đăng nhập; tin bất động sản đang ở trạng thái `APPROVED` |
| **Luồng sự kiện chính** | 1. Tại trang chi tiết `/properties/{id}`, người dùng chọn thời gian hẹn ở tương lai và nhập ghi chú.<br>2. `AppointmentService.create()` kiểm tra tính hợp lệ, lưu bản ghi `Appointment` trạng thái `PENDING`.<br>3. `EmailService` gửi email thông báo bất đồng bộ (`@Async`) đến môi giới sở hữu tin đăng.<br>4. Môi giới vào `/agent/appointments` để xác nhận (`CONFIRMED`) hoặc hủy (`CANCELLED`). |
| **Luồng ngoại lệ** | - Thời gian chọn ở quá khứ: báo lỗi `@Future`.<br>- Chủ tin tự đặt lịch xem tin của chính mình: hệ thống từ chối kèm thông báo lỗi. |
| **Kết quả sau thực hiện** | Lịch hẹn được lưu và đồng bộ trạng thái giữa người mua và môi giới. |

#### Bảng 2.5: Đặc tả Use Case — Kiểm duyệt tin đăng
| Hạng mục | Nội dung |
| :--- | :--- |
| **Tác nhân** | Quản trị viên (`ADMIN`) |
| **Điều kiện tiên quyết** | Đăng nhập bằng tài khoản `ADMIN`; tồn tại tin đăng ở trạng thái `PENDING` |
| **Luồng sự kiện chính** | 1. Admin truy cập `/admin/properties?status=PENDING` để xem danh sách tin chờ duyệt.<br>2. Admin xem trước nội dung chi tiết tin đăng, sau đó nhấn **Phê duyệt** hoặc **Từ chối**.<br>3. `PropertyService.moderate()` cập nhật trạng thái sang `APPROVED` hoặc `REJECTED` và gọi `EmailService` gửi thông báo cho chủ tin. |
| **Luồng ngoại lệ** | Người dùng không có quyền `ADMIN` truy cập `/admin/properties`: Spring Security chặn và chuyển đến trang lỗi `403`. |
| **Kết quả sau thực hiện** | Tin `APPROVED` xuất hiện ngay trên trang chủ, kết quả tìm kiếm và bản đồ công khai. |

---

# CHƯƠNG 3. THIẾT KẾ HỆ THỐNG

## 3.1. Thiết kế kiến trúc tổng thể

PropHub áp dụng mô hình **Layered Architecture (Kiến trúc phân tầng)** chuẩn của Spring Boot, tách biệt rõ trách nhiệm giữa các tầng:
- **Presentation Layer (`controller/`, `templates/`):** Tiếp nhận HTTP Request, xác thực đầu vào DTO (`@Valid`), điều phối Service và trả về giao diện Thymeleaf.
- **Security Layer (`config/SecurityConfig`):** Chặn và kiểm tra xác thực/phân quyền thông qua chuỗi bộ lọc `SecurityFilterChain`.
- **Business Logic Layer (`service/`):** Xử lý toàn bộ nghiệp vụ, kiểm tra quyền sở hữu (Ownership), quản lý giao dịch (`@Transactional`) và điều phối lưu trữ tệp / gửi email bất đồng bộ.
- **Data Access Layer (`repository/`):** Giao tiếp với MySQL thông qua Spring Data JPA và truy vấn động `PropertySpecification`.

### Hình 3.1: Sơ đồ kiến trúc tổng thể và luồng xử lý yêu cầu của PropHub

```mermaid
flowchart LR
    Browser["Trình duyệt<br/>(Thymeleaf + Tailwind + Leaflet + Chart.js)"]
    Sec["Spring Security<br/>(SecurityFilterChain + BCrypt)"]
    Ctrl["Controller Layer<br/>(Home, Property, Agent, Admin, Auth...)"]
    Svc["Service Layer<br/>(Business Logic + Ownership Check + @Transactional)"]
    Repo["Repository Layer<br/>(JpaRepository + PropertySpecification)"]
    DB[("MySQL 8.4<br/>(Docker Compose)")]
    Store[("File Storage<br/>(Local uploads/ hoặc Cloudinary)")]
    Mail["Spring Mail<br/>(@Async SMTP)"]

    Browser -->|HTTP Request| Sec
    Sec -->|Authorized| Ctrl
    Ctrl -->|DTO| Svc
    Svc --> Repo
    Repo --> DB
    Svc --> Store
    Svc -.->|Async| Mail
    Ctrl -->|Model + View| Browser
```

## 3.2. Thiết kế cơ sở dữ liệu

### Hình 3.2: Sơ đồ thực thể quan hệ (ERD) cơ sở dữ liệu PropHub

```mermaid
erDiagram
    users ||--o{ properties : "owns (owner_id)"
    categories ||--o{ properties : "classifies (category_id)"
    properties ||--o{ property_images : "has (property_id)"
    users ||--o{ favorites : "saves (user_id)"
    properties ||--o{ favorites : "saved_in (property_id)"
    users ||--o{ appointments : "books (buyer_id)"
    properties ||--o{ appointments : "scheduled_for (property_id)"
    users ||--o{ reports : "submits (reporter_id)"
    properties ||--o{ reports : "reported_in (property_id)"

    users {
        BIGINT id PK
        VARCHAR full_name
        VARCHAR email UK
        VARCHAR password
        VARCHAR phone
        VARCHAR avatar_url
        VARCHAR role
        BOOLEAN enabled
        DATETIME created_at
    }
    categories {
        BIGINT id PK
        VARCHAR name UK
        VARCHAR slug UK
    }
    properties {
        BIGINT id PK
        VARCHAR title
        VARCHAR slug UK
        TEXT description
        DECIMAL price
        DOUBLE area
        INT bedrooms
        INT bathrooms
        VARCHAR address
        VARCHAR city
        VARCHAR district
        VARCHAR ward
        DOUBLE latitude
        DOUBLE longitude
        VARCHAR listing_type
        VARCHAR status
        VARCHAR legal_status
        BIGINT views_count
        DATETIME created_at
        DATETIME updated_at
        BIGINT category_id FK
        BIGINT owner_id FK
    }
    property_images {
        BIGINT id PK
        VARCHAR image_url
        BOOLEAN is_primary
        BIGINT property_id FK
    }
    favorites {
        BIGINT id PK
        BIGINT user_id FK
        BIGINT property_id FK
        DATETIME created_at
    }
    appointments {
        BIGINT id PK
        BIGINT property_id FK
        BIGINT buyer_id FK
        DATETIME appointment_time
        VARCHAR note
        VARCHAR status
        DATETIME created_at
    }
    reports {
        BIGINT id PK
        BIGINT property_id FK
        BIGINT reporter_id FK
        VARCHAR reason
        VARCHAR status
        DATETIME created_at
    }
```

> **Ghi chú thiết kế:** Vai trò người dùng được chuẩn hóa bằng kiểu liệt kê `Role` (`USER`, `AGENT`, `ADMIN`) lưu trực tiếp trên cột `users.role` giúp đơn giản hóa phân quyền 1-vai-trò/tài khoản. Thông tin khu vực hành chính (`city`, `district`, `ward`) cùng tọa độ (`latitude`, `longitude`) được lưu trực tiếp trên bảng `properties` và đánh chỉ mục trên `city`, `status`, `listing_type` để tối ưu tốc độ truy vấn tìm kiếm đa điều kiện.

### Chi tiết các bảng dữ liệu

#### Bảng 3.1: Bảng `users` (Người dùng)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính người dùng |
| `full_name` | `VARCHAR(120)` | NOT NULL | Họ và tên |
| `email` | `VARCHAR(150)` | NOT NULL, UNIQUE | Email đăng nhập duy nhất |
| `password` | `VARCHAR(255)` | NOT NULL | Mật khẩu đã băm BCrypt |
| `phone` | `VARCHAR(25)` | NULL | Số điện thoại liên hệ |
| `avatar_url` | `VARCHAR(500)` | NULL | Đường dẫn ảnh đại diện |
| `role` | `VARCHAR(20)` | NOT NULL | Vai trò (`USER`, `AGENT`, `ADMIN`) |
| `enabled` | `BOOLEAN` | NOT NULL, DEFAULT TRUE | Trạng thái hoạt động (khóa/mở khóa) |
| `created_at` | `DATETIME` | NOT NULL | Thời điểm tạo tài khoản |

#### Bảng 3.2: Bảng `categories` (Danh mục bất động sản)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính danh mục |
| `name` | `VARCHAR(100)` | NOT NULL, UNIQUE | Tên loại hình (Căn hộ, Nhà phố, Biệt thự...) |
| `slug` | `VARCHAR(120)` | NOT NULL, UNIQUE | Đường dẫn thân thiện SEO |

#### Bảng 3.3: Bảng `properties` (Tin đăng bất động sản)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính tin đăng |
| `title` | `VARCHAR(250)` | NOT NULL | Tiêu đề tin đăng |
| `slug` | `VARCHAR(280)` | NOT NULL, UNIQUE | Định danh URL duy nhất |
| `description` | `TEXT` | NOT NULL | Mô tả chi tiết bất động sản |
| `price` | `DECIMAL(18,0)` | NOT NULL | Mức giá tính theo VNĐ |
| `area` | `DOUBLE` | NOT NULL | Diện tích (m²) |
| `bedrooms`, `bathrooms` | `INT` | NULL | Số phòng ngủ, số phòng tắm/WC |
| `address`, `city`, `district`, `ward` | `VARCHAR` | NOT NULL (`ward` NULL) | Địa chỉ và đơn vị hành chính |
| `latitude`, `longitude` | `DOUBLE` | NULL | Tọa độ GPS hiển thị trên Leaflet |
| `listing_type` | `VARCHAR(20)` | NOT NULL, INDEX | Hình thức (`SALE` / `RENT`) |
| `status` | `VARCHAR(20)` | NOT NULL, INDEX | Trạng thái (`PENDING`, `APPROVED`, `REJECTED`, `SOLD`, `HIDDEN`) |
| `legal_status` | `VARCHAR(120)` | NULL | Tình trạng pháp lý (Sổ hồng, Sổ đỏ...) |
| `views_count` | `BIGINT` | NOT NULL, DEFAULT 0 | Số lượt xem chi tiết |
| `category_id` | `BIGINT` | FK → `categories(id)` | Danh mục bất động sản |
| `owner_id` | `BIGINT` | FK → `users(id)` | Chủ tin / Môi giới đăng tin |
| `created_at`, `updated_at` | `DATETIME` | NOT NULL | Thời điểm tạo và cập nhật |

#### Bảng 3.4: Bảng `property_images` (Hình ảnh bất động sản)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính hình ảnh |
| `image_url` | `VARCHAR(500)` | NOT NULL | Đường dẫn ảnh cục bộ (`/uploads/...`) hoặc URL ảnh |
| `is_primary` | `BOOLEAN` | NOT NULL, DEFAULT FALSE | Đánh dấu ảnh đại diện chính của tin |
| `property_id` | `BIGINT` | FK → `properties(id)` | Tin đăng sở hữu hình ảnh |

#### Bảng 3.5: Bảng `favorites` (Tin yêu thích)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính |
| `user_id` | `BIGINT` | FK → `users(id)` | Người lưu tin |
| `property_id` | `BIGINT` | FK → `properties(id)` | Tin được lưu (Unique trên `user_id + property_id`) |
| `created_at` | `DATETIME` | NOT NULL | Thời điểm lưu |

#### Bảng 3.6: Bảng `appointments` (Lịch hẹn xem nhà)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính lịch hẹn |
| `property_id` | `BIGINT` | FK → `properties(id)` | Bất động sản muốn xem |
| `buyer_id` | `BIGINT` | FK → `users(id)` | Khách hàng đặt lịch |
| `appointment_time` | `DATETIME` | NOT NULL | Ngày giờ hẹn xem nhà |
| `note` | `VARCHAR(500)` | NULL | Ghi chú kèm theo |
| `status` | `VARCHAR(20)` | NOT NULL | `PENDING`, `CONFIRMED`, `CANCELLED`, `COMPLETED` |
| `created_at` | `DATETIME` | NOT NULL | Thời điểm đặt lịch |

#### Bảng 3.7: Bảng `reports` (Báo cáo tin vi phạm)
| Tên cột | Kiểu dữ liệu | Ràng buộc | Ý nghĩa |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | PK, Auto Increment | Khóa chính báo cáo |
| `property_id` | `BIGINT` | FK → `properties(id)` | Tin bị báo cáo |
| `reporter_id` | `BIGINT` | FK → `users(id)` | Người gửi báo cáo |
| `reason` | `VARCHAR(500)` | NOT NULL | Lý do vi phạm |
| `status` | `VARCHAR(20)` | NOT NULL | `OPEN` hoặc `RESOLVED` |
| `created_at` | `DATETIME` | NOT NULL | Thời điểm gửi báo cáo |

## 3.3. Thiết kế luồng xử lý và biểu đồ hành vi

### Hình 3.3: Biểu đồ tuần tự — Luồng tìm kiếm, lọc đa điều kiện và phân trang

```mermaid
sequenceDiagram
    actor User as Người dùng
    participant Ctrl as PropertyController
    participant Svc as PropertyServiceImpl
    participant Spec as PropertySpecification
    participant Repo as PropertyRepository
    participant DB as MySQL

    User->>Ctrl: GET /properties?city=Hà Nội&minPrice=...&sort=price_asc&page=0
    Ctrl->>Svc: searchApproved(SearchCriteria, page, size)
    Svc->>Svc: resolveSort("price_asc") & PageRequest.of(...)
    Svc->>Spec: filterApproved(criteria)
    Spec-->>Svc: Specification<Property>
    Svc->>Repo: findAll(spec, pageable) [@EntityGraph]
    Repo->>DB: SELECT properties + category + owner + images WHERE ... LIMIT/OFFSET
    DB-->>Repo: ResultSet + Total Count
    Repo-->>Svc: Page<Property>
    Svc-->>Ctrl: Page<Property>
    Ctrl-->>User: Render public/properties.html (Grid + Pagination + MapPoints)
```

### Hình 3.4: Biểu đồ tuần tự — Luồng đặt lịch xem nhà và gửi email bất đồng bộ

```mermaid
sequenceDiagram
    actor Buyer as Người tìm nhà
    participant Ctrl as AppointmentController
    participant Svc as AppointmentServiceImpl
    participant Repo as AppointmentRepository
    participant Mail as EmailServiceImpl (@Async)

    Buyer->>Ctrl: POST /appointments/property/{id} (appointmentTime, note)
    Ctrl->>Ctrl: Validate @Valid AppointmentRequest
    Ctrl->>Svc: create(propertyId, buyerId, request)
    Svc->>Svc: Kiểm tra tin APPROVED & buyer != owner
    Svc->>Repo: save(Appointment [PENDING])
    Repo-->>Svc: Saved Appointment
    Svc--)Mail: sendSimpleEmail(owner.email, subject, body) [Async]
    Svc-->>Ctrl: Saved Appointment
    Ctrl-->>Buyer: Redirect /appointments + Flash successMessage
```

### Hình 3.5: Biểu đồ trạng thái — Vòng đời trạng thái của tin đăng bất động sản

```mermaid
stateDiagram-v2
    [*] --> PENDING : Môi giới đăng tin mới
    PENDING --> APPROVED : Admin phê duyệt
    PENDING --> REJECTED : Admin từ chối
    REJECTED --> PENDING : Môi giới chỉnh sửa & gửi lại
    APPROVED --> SOLD : Môi giới đánh dấu đã giao dịch
    APPROVED --> HIDDEN : Môi giới tạm ẩn tin
    PENDING --> HIDDEN : Môi giới tạm ẩn tin
    HIDDEN --> PENDING : Môi giới đăng lại (chờ duyệt)
    APPROVED --> REJECTED : Admin thu hồi / từ chối
```

## 3.4. Thiết kế giao diện người dùng

### Hình 3.6: Sơ đồ cấu trúc trang (Sitemap) của PropHub

```mermaid
flowchart TD
    Home["Trang chủ (/)<br/>Hero Search + Tin mới + Bản đồ + Xem nhiều"]
    Search["Tìm kiếm (/properties)<br/>Bộ lọc đa điều kiện + Bản đồ + Phân trang"]
    Detail["Chi tiết BĐS (/properties/{id})<br/>Gallery + Bản đồ + Tính vay + Đặt lịch + Báo cáo"]
    Auth["Đăng nhập (/login) & Đăng ký (/register)"]
    UserArea["Khu vực Thành viên<br/>/profile · /favorites · /appointments"]
    AgentArea["Kênh Môi giới (/agent/**)<br/>Quản lý tin · Đăng/Sửa tin · Lịch hẹn khách"]
    AdminArea["Trang Quản trị (/admin/**)<br/>Dashboard Chart.js · Duyệt tin · Users · Danh mục · Báo cáo"]

    Home --> Search
    Home --> Detail
    Home --> Auth
    Search --> Detail
    Auth --> UserArea
    Auth --> AgentArea
    Auth --> AdminArea
```

### Quy ước thiết kế & trải nghiệm người dùng (UI/UX)
- **Bảng màu chuyên nghiệp cho bất động sản:** Kết hợp **Xanh navy / Slate (`#0f172a`, `#1e293b`)** cho thanh điều hướng và nút hành động chính nhằm tạo cảm giác tin cậy, cùng điểm nhấn **Xanh ngọc (`#0d9488`, `#14b8a6`)** cho giá bán/nút đăng tin và **Hổ phách (`#f59e0b`)** cho trạng thái chờ duyệt.
- **Bố cục chuẩn hóa:** Dùng thẻ (Card) tỷ lệ ảnh `16:10`, hiển thị rõ giá, diện tích, khu vực, số phòng và nút tim lưu nhanh; luôn có trạng thái trống (Empty State) kèm nút gợi ý hành động khi chưa có dữ liệu.

---

# CHƯƠNG 4. CÀI ĐẶT VÀ TRIỂN KHAI HỆ THỐNG

## 4.1. Tổ chức cấu trúc thư mục mã nguồn

```text
prophub/
├── pom.xml                           # Khai báo Spring Boot 3.4.5, Java 21 và dependencies
├── docker-compose.yml                # Khởi chạy MySQL 8.4 + Adminer ở môi trường local
├── docker-compose.prod.yml           # Triển khai production: MySQL 8.4 + PropHub + Tailscale Funnel
├── Dockerfile                        # Multi-stage build (Maven + Eclipse Temurin 21 JRE)
├── .env.example                      # Mẫu biến môi trường triển khai (không chứa khóa bí mật)
├── tailscale/serve.json              # Cấu hình Tailscale Funnel proxy HTTPS 443 -> prophub-app:8080
├── mvnw / mvnw.cmd                   # Maven Wrapper chạy không cần cài Maven global
└── src/
    ├── main/
    │   ├── java/com/prophub/
    │   │   ├── ProphubApplication.java
    │   │   ├── config/               # SecurityConfig, WebMvcConfig, PasswordConfig, DataSeeder, CustomUserDetails*
    │   │   ├── controller/           # Home, Property, Auth, Profile, Favorite, Appointment, Report, Agent*, Admin*
    │   │   ├── dto/                  # RegisterRequest, ProfileUpdateRequest, PropertyFormRequest, SearchCriteria...
    │   │   ├── entity/               # User, Category, Property, PropertyImage, Favorite, Appointment, Report
    │   │   ├── enums/                # Role, ListingType, PropertyStatus, AppointmentStatus, ReportStatus
    │   │   ├── exception/            # GlobalExceptionHandler, ResourceNotFoundException, AccessDeniedBusinessException
    │   │   ├── repository/           # 7 JpaRepository & PropertySpecification
    │   │   ├── service/              # Service interfaces & impl/ (Property, User, Category, Favorite, Appointment, Report, Storage, Email)
    │   │   └── util/                 # FormatUtil, FileUploadUtil
    │   └── resources/
    │       ├── application.yml       # Cấu hình datasource, JPA, multipart, mail, storage, seed
    │       ├── static/css/app.css    # Tinh chỉnh CSS bổ sung
    │       └── templates/            # layout/, fragments/, auth/, public/, user/, agent/, admin/, error/
    └── test/
        ├── java/com/prophub/         # ProphubApplicationTests, WebIntegrationTests
        └── resources/application-test.yml
```

**Bảng 4.1:** Vai trò các gói mã nguồn chính trong hệ thống.

| Gói (Package) | Vai trò |
| :--- | :--- |
| `com.prophub.config` | Cấu hình bảo mật `SecurityFilterChain`, tài nguyên tĩnh `/uploads/**`, mã hóa BCrypt và nạp dữ liệu mẫu `DataSeeder` |
| `com.prophub.entity` & `enums` | Ánh xạ 7 bảng quan hệ trong MySQL và chuẩn hóa các trạng thái nghiệp vụ |
| `com.prophub.dto` | Tách biệt dữ liệu nhận từ form khỏi Entity, gắn ràng buộc Jakarta Bean Validation |
| `com.prophub.repository` | Cung cấp các phương thức truy vấn JPA, `@EntityGraph` và `PropertySpecification` |
| `com.prophub.service` | Triển khai logic nghiệp vụ, kiểm tra quyền sở hữu (Ownership), lưu tệp và gửi mail `@Async` |
| `com.prophub.controller` | Tiếp nhận đường dẫn web cho Public, User, Agent và Admin |
| `com.prophub.exception` | Bắt ngoại lệ tập trung và trả về trang lỗi thân thiện `403`, `404`, `500` |

## 4.2. Cài đặt các xử lý kỹ thuật nổi bật

### 1. Bộ lọc động đa điều kiện bằng `JpaSpecificationExecutor`
Thay vì viết hàng chục phương thức `findBy...` rời rạc trong Repository, hệ thống sử dụng `PropertySpecification` (Criteria API) để ghép động các điều kiện lọc khác `null` và luôn chỉ trả về tin đã duyệt (`APPROVED`):

```java
public static Specification<Property> filterApproved(SearchCriteria criteria) {
    return (root, query, cb) -> {
        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.equal(root.get("status"), PropertyStatus.APPROVED));
        if (criteria.getKeyword() != null && !criteria.getKeyword().isBlank()) {
            String pattern = "%" + criteria.getKeyword().trim().toLowerCase() + "%";
            predicates.add(cb.or(
                cb.like(cb.lower(root.get("title")), pattern),
                cb.like(cb.lower(root.get("address")), pattern),
                cb.like(cb.lower(root.get("district")), pattern),
                cb.like(cb.lower(root.get("city")), pattern)
            ));
        }
        if (criteria.getMinPrice() != null)
            predicates.add(cb.greaterThanOrEqualTo(root.get("price"), criteria.getMinPrice()));
        if (criteria.getMaxPrice() != null)
            predicates.add(cb.lessThanOrEqualTo(root.get("price"), criteria.getMaxPrice()));
        return cb.and(predicates.toArray(new Predicate[0]));
    };
}
```

### 2. Phân quyền đường dẫn và kiểm tra quyền sở hữu (Spring Security 6)
Cấu hình `SecurityConfig` phân tách rõ 4 vùng truy cập kết hợp Remember-Me và trang lỗi `403`:

```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/", "/properties/**", "/login", "/register",
                     "/css/**", "/js/**", "/images/**", "/uploads/**", "/error").permitAll()
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .requestMatchers("/agent/**").hasAnyRole("AGENT", "ADMIN")
    .requestMatchers("/favorites/**", "/appointments/**", "/profile/**", "/reports/**").authenticated()
    .anyRequest().authenticated()
)
```
Ở tầng Service (`PropertyServiceImpl`, `AppointmentServiceImpl`), mọi thao tác sửa/xóa tin hoặc duyệt lịch hẹn đều đi qua `verifyOwnership(...)` để ngăn người dùng sửa dữ liệu của tài khoản khác dù biết ID.

### 3. Upload nhiều ảnh linh hoạt (Local Storage & Dự phòng Cloudinary)
Hệ thống định nghĩa giao diện `FileStorageService` với 2 cài đặt chuyển đổi qua `@ConditionalOnProperty(name = "app.storage.provider")`:
- `LocalFileStorageService` (mặc định `local`): kiểm tra MIME type & đuôi file qua `FileUploadUtil`, đổi tên file bằng UUID chống trùng lặp và lưu vào thư mục `uploads/` (phục vụ qua `WebMvcConfig`).
- `CloudinaryFileStorageService` (`cloudinary`): cấu hình sẵn biến môi trường `CLOUDINARY_CLOUD_NAME`, `CLOUDINARY_API_KEY`, `CLOUDINARY_API_SECRET` để chuyển sang lưu trữ đám mây khi triển khai production.

### 4. Bản đồ tương tác Leaflet.js & Gửi Email bất đồng bộ (`@Async`)
- **Bản đồ số:** Tại form đăng tin (`agent/property-form.html`), sự kiện `map.on('click', ...)` tự động cập nhật tọa độ `latitude`/`longitude` vào form; tại trang chủ và trang tìm kiếm, danh sách tọa độ được truyền qua `th:inline="javascript"` để hiển thị marker kèm popup giá và đường dẫn chi tiết.
- **Email thông báo:** `EmailServiceImpl.sendSimpleEmail(...)` được gắn `@Async` (kết hợp `@EnableAsync` tại `ProphubApplication`) giúp việc duyệt tin hoặc đặt lịch phản hồi ngay lập tức mà không chờ kết nối SMTP; tự động bỏ qua an toàn khi `MAIL_ENABLED=false`.

## 4.3. Hướng dẫn cài đặt môi trường và chạy cục bộ

### Yêu cầu môi trường
- **Java:** JDK 21 trở lên (đã kiểm chứng trên JDK 22 biên dịch mục tiêu Java 21).
- **Docker Desktop:** Dùng để khởi chạy nhanh MySQL 8.4 và Adminer.
- **Build tool:** Không cần cài Maven global vì dự án đã tích hợp sẵn **Maven Wrapper (`mvnw.cmd` / `./mvnw`)**.

### Trình tự khởi chạy từng bước
1. **Tải mã nguồn từ GitHub** và di chuyển vào thư mục gốc dự án.
2. **Khởi động MySQL 8.4 và Adminer:**
   ```powershell
   docker compose up -d
   ```
   - MySQL chạy tại cổng `3306` với CSDL mặc định `prophub`, user `root`, mật khẩu `prophub123`.
   - Giao diện Adminer truy cập tại `http://localhost:8081` (chọn System: `MySQL`, Server: `mysql`).
3. **Kiểm tra cấu hình trong `src/main/resources/application.yml`:**
   - Khi chạy local, các thông số kết nối đều có giá trị mặc định khớp với `docker-compose.yml`.
   - Hibernate tự động tạo/cập nhật lược đồ bảng (`ddl-auto: update`) và `DataSeeder` tự động nạp 3 tài khoản mẫu, 6 danh mục và 12 bất động sản mẫu ở lần chạy đầu tiên.
4. **Khởi động ứng dụng Spring Boot:**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```
5. Mở trình duyệt và truy cập **`http://localhost:8080`**.

## 4.4. Quy trình triển khai ứng dụng trực tuyến

Nhóm đã triển khai thực tế hệ thống PropHub lên **Google Cloud Platform (Compute Engine)** tại đường dẫn công khai có chứng chỉ HTTPS hợp lệ: **[https://prophub.tail3d1b90.ts.net](https://prophub.tail3d1b90.ts.net)**.

### Kiến trúc đóng gói & triển khai
- **Đóng gói ứng dụng (`Dockerfile` multi-stage):**
  - **Stage 1 (`maven:3.9.9-eclipse-temurin-21-alpine`):** Tải thư viện và đóng gói file `target/*.jar`.
  - **Stage 2 (`eclipse-temurin:21-jre-alpine`):** Chỉ chứa JRE 21 gọn nhẹ và chạy dưới tài khoản không đặc quyền (`USER prophub`) để tăng cường bảo mật.
- **Hạ tầng máy chủ:** Máy ảo **Google Compute Engine** (`prophub-vm`, cấu hình `e2-medium` 2 vCPU / 4 GB RAM, Ubuntu 24.04 LTS, ổ đĩa 30 GB, vùng `asia-southeast1` Singapore).
- **Cấp tên miền HTTPS công khai bằng Tailscale Funnel (`docker-compose.prod.yml` + `tailscale/serve.json`):**
  - Chạy đồng bộ 3 container (`prophub-mysql`, `prophub-app`, `prophub-tailscale`) trên cùng mạng Docker nội bộ; không cần mở cổng `8080` ra ngoài Internet.
  - Tailscale Funnel tự động cấp chứng chỉ TLS/SSL (Let's Encrypt) cho tên miền `prophub.tail3d1b90.ts.net` và chuyển tiếp lưu lượng HTTPS `:443` về `http://prophub-app:8080`.
  - Trong `application.yml`, thuộc tính `server.forward-headers-strategy: native` được bật để Spring Boot và Spring Security xử lý chính xác các header `X-Forwarded-Proto` và `X-Forwarded-Host` khi chuyển hướng đăng nhập/đăng xuất qua HTTPS.
- **Lệnh triển khai trên máy chủ VM:**
  ```bash
  git clone https://github.com/caominhtien96/prophub-j2ee.git
  cd prophub-j2ee
  cp .env.example .env   # Điền DB_PASSWORD, REMEMBER_ME_KEY, TS_AUTHKEY
  docker compose -f docker-compose.prod.yml up -d --build
  ```

**Bảng 4.2:** Danh sách biến môi trường bảo mật khi triển khai thực tế (`.env` trên VM, không commit lên GitHub).

| Biến môi trường | Mặc định (Dev) | Mục đích |
| :--- | :--- | :--- |
| `PORT` / `SERVER_PORT` | `8080` | Cổng lắng nghe của ứng dụng |
| `DB_HOST`, `DB_PORT`, `DB_NAME` | `localhost`, `3306`, `prophub` | Địa chỉ máy chủ CSDL MySQL (`mysql` trong Docker) |
| `DB_USERNAME`, `DB_PASSWORD` | `root`, `prophub123` | Thông tin xác thực CSDL |
| `SEED_ENABLED`, `SEED_DEFAULT_PASSWORD` | `true`, `Nhom17@2026` | Bật/tắt dữ liệu mẫu và mật khẩu khởi tạo |
| `REMEMBER_ME_KEY` | `prophub-dev-...` | Khóa bí mật ký cookie Remember-Me |
| `TS_HOSTNAME`, `TS_AUTHKEY` | `prophub`, *(từ `.env`)* | Tên node và khóa xác thực Tailscale Funnel |
| `STORAGE_PROVIDER`, `UPLOAD_DIR` | `local`, `/app/uploads` | Lưu ảnh cục bộ trên Docker Volume hoặc `cloudinary` |
| `MAIL_ENABLED`, `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD` | `false`, *(trống)* | Bật/cấu hình SMTP gửi email tự động |

### Kiểm tra tình trạng hoạt động trực tuyến
- Kiểm tra trạng thái container: `docker ps` xác nhận cả `prophub-mysql (healthy)`, `prophub-app`, `prophub-tailscale` đều đang chạy ổn định.
- Kiểm tra trạng thái Funnel: `docker exec prophub-tailscale tailscale funnel status` xác nhận `https://prophub.tail3d1b90.ts.net (Funnel on) -> http://prophub-app:8080`.
- Kiểm tra truy cập thực tế: truy cập `https://prophub.tail3d1b90.ts.net` trả về trang chủ PropHub cùng đầy đủ dữ liệu mẫu, bản đồ Leaflet và xác thực tài khoản hoạt động bình thường.

---

# CHƯƠNG 5. KIỂM THỬ VÀ KẾT QUẢ THỰC HIỆN

## 5.1. Kịch bản và kết quả kiểm thử hệ thống

Bên cạnh kiểm thử thủ công trên trình duyệt, nhóm đã viết bộ kiểm thử tích hợp tự động bằng **JUnit 5 + Spring Boot Test + MockMvc** (`ProphubApplicationTests` và `WebIntegrationTests`, chạy trên H2 in-memory profile `test` với lệnh `.\mvnw.cmd clean test`). Kết quả đạt **7/7 test cases thành công (`BUILD SUCCESS`)**.

**Bảng 5.1:** Tổng hợp kịch bản và kết quả kiểm thử các chức năng chính.

| Mã TC | Chức năng kiểm thử | Dữ liệu đầu vào / Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
| :-: | :--- | :--- | :--- | :--- | :-: |
| **TC01** | Truy cập trang công khai | GET `/`, `/properties`, `/login`, `/register` (chưa đăng nhập) | Trả về HTTP 200, hiển thị đầy đủ giao diện & tin mẫu | HTTP 200, hiển thị đúng 10 tin `APPROVED` | **Đạt** |
| **TC02** | Đăng ký trùng email | POST `/register` với email `user@prophub.vn` đã tồn tại | Chặn đăng ký, hiển thị lỗi *"Email này đã được đăng ký"* | Hiển thị đúng thông báo lỗi trên form | **Đạt** |
| **TC03** | Tìm kiếm & lọc đa điều kiện | GET `/properties?city=Hà Nội&listingType=SALE` | Chỉ hiển thị các tin bán tại Hà Nội đã được duyệt | Trả về đúng danh sách và số lượng kết quả | **Đạt** |
| **TC04** | Lọc không có kết quả / giá bất hợp lý | GET `/properties?minPrice=999999999999` | Không gây lỗi server, hiển thị Empty State thân thiện | Hiển thị *"Không tìm thấy bất động sản nào phù hợp"* | **Đạt** |
| **TC05** | Xem chi tiết tin không tồn tại | GET `/properties/999999` | Trả về HTTP 404 và trang `error/404.html` | Trả về HTTP 404, giao diện 404 thân thiện | **Đạt** |
| **TC06** | Phân quyền `USER` truy cập `/admin/**` và `/agent/**` | Đăng nhập `user@prophub.vn`, GET `/admin/dashboard`, `/agent/properties` | Bị chặn với mã HTTP 403 | HTTP 403 Forbidden cho cả hai đường dẫn | **Đạt** |
| **TC07** | Phân quyền `AGENT` truy cập `/agent/**` và `/admin/**` | Đăng nhập `agent@prophub.vn`, GET `/agent/properties`, `/admin/dashboard` | Truy cập `/agent/**` (200), bị chặn `/admin/**` (403) | `/agent/properties` 200; `/admin/dashboard` 403 | **Đạt** |
| **TC08** | Đăng tin mới kèm ảnh & tọa độ | `AGENT` gửi form hợp lệ + 2 ảnh JPG + tọa độ Leaflet | Tạo tin trạng thái `PENDING`, lưu ảnh vào `/uploads/` | Lưu thành công vào `properties` & `property_images` | **Đạt** |
| **TC09** | Đặt lịch & xác nhận lịch xem nhà | `USER` đặt lịch tương lai → `AGENT` nhấn *Xác nhận* | Tạo lịch `PENDING` → chuyển sang `CONFIRMED` | Trạng thái đồng bộ ở cả 2 màn hình người mua & môi giới | **Đạt** |
| **TC10** | Kiểm duyệt & Quản trị `ADMIN` | Đăng nhập `admin@prophub.vn`, truy cập Dashboard, duyệt tin, quản lý user/danh mục/báo cáo | Toàn bộ route `/admin/**` trả về 200; tin duyệt chuyển sang `APPROVED` | Đạt 100%, biểu đồ Chart.js hiển thị chính xác | **Đạt** |

## 5.2. Kết quả giao diện và minh họa chức năng

*(Hướng dẫn hoàn thiện trước khi xuất PDF: Chụp ảnh màn hình ứng dụng đang chạy tại `http://localhost:8080` và lưu vào thư mục `docs/images/` theo đúng tên tệp bên dưới.)*

### 1. Giao diện Trang chủ và Bản đồ bất động sản
![Hình 5.1: Trang chủ PropHub với thanh tìm kiếm nhanh, tin mới nhất và bản đồ Leaflet](docs/images/01-home.png)
*Hình 5.1: Trang chủ hiển thị thanh tìm kiếm đa tiêu chí, danh sách 6 bất động sản mới nhất đã kiểm duyệt và bản đồ số Leaflet ghim toàn bộ vị trí tin đăng tại Hà Nội, TP.HCM, Đà Nẵng.*

### 2. Giao diện Tìm kiếm đa điều kiện, Phân trang và Bản đồ
![Hình 5.2: Trang tìm kiếm và lọc kết hợp nhiều tiêu chí](docs/images/02-search-properties.png)
*Hình 5.2: Bộ lọc động truy vấn trực tiếp bảng `properties` thông qua `PropertySpecification`, cho phép kết hợp khu vực, khoảng giá, diện tích, phòng ngủ, sắp xếp và bật/tắt bản đồ kết quả.*

### 3. Giao diện Chi tiết bất động sản & Công cụ tính khoản vay
![Hình 5.3: Trang chi tiết bất động sản kèm gallery ảnh, bản đồ và tính khoản vay](docs/images/03-property-detail.png)
*Hình 5.3: Hiển thị bộ sưu tập ảnh, thông số pháp lý, bản đồ ghim vị trí chính xác, widget tính trả góp hàng tháng, nút lưu tin yêu thích, form đặt lịch xem nhà và modal báo cáo vi phạm; mỗi lượt truy cập tự động cộng `views_count` trong CSDL.*

### 4. Giao diện Đăng nhập và Đăng ký tài khoản
![Hình 5.4: Trang đăng nhập và đăng ký có kiểm tra hợp lệ dữ liệu](docs/images/04-auth-login-register.png)
*Hình 5.4: Form đăng nhập hỗ trợ Remember-Me và form đăng ký chọn vai trò (`USER`/`AGENT`) có kiểm tra dữ liệu đầu vào (`@Valid`) và mã hóa mật khẩu BCrypt vào bảng `users`.*

### 5. Giao diện Danh sách yêu thích & Lịch hẹn của Người tìm nhà
![Hình 5.5: Trang danh sách yêu thích và lịch hẹn xem nhà của người mua](docs/images/05-user-favorites-appointments.png)
*Hình 5.5: Dữ liệu đồng bộ trực tiếp từ bảng `favorites` và `appointments`, cho phép người dùng bỏ lưu tin hoặc hủy lịch hẹn đang chờ xác nhận.*

### 6. Giao diện Đăng tin mới kèm chọn tọa độ bản đồ (Môi giới)
![Hình 5.6: Form đăng tin bất động sản cho Môi giới kèm bản đồ chọn tọa độ](docs/images/06-agent-property-form.png)
*Hình 5.6: Môi giới nhập thông tin tin đăng, click trực tiếp lên bản đồ Leaflet để lấy `latitude/longitude` và tải lên nhiều hình ảnh cùng lúc; tin mới lưu với trạng thái mặc định `PENDING`.*

### 7. Giao diện Quản lý tin đăng & Lịch hẹn khách đặt (Môi giới)
![Hình 5.7: Bảng quản lý tin đăng và duyệt lịch hẹn của Môi giới](docs/images/07-agent-management.png)
*Hình 5.7: Cho phép môi giới chỉnh sửa, ẩn tin (`HIDDEN`), đánh dấu đã giao dịch (`SOLD`) và xác nhận/hoàn thành/hủy lịch hẹn từ khách hàng.*

### 8. Giao diện Admin Dashboard & Biểu đồ thống kê Chart.js
![Hình 5.8: Bảng điều khiển quản trị với thẻ KPI và biểu đồ Chart.js](docs/images/08-admin-dashboard.png)
*Hình 5.8: Tổng hợp số liệu thực tế từ CSDL (tổng tin đăng, tin chờ duyệt, tổng người dùng, tổng lịch hẹn, báo cáo mở) và trực quan hóa bằng biểu đồ cột & biểu đồ tròn Chart.js.*

### 9. Giao diện Kiểm duyệt tin đăng (Admin)
![Hình 5.9: Màn hình kiểm duyệt tin chờ duyệt của Quản trị viên](docs/images/09-admin-moderation.png)
*Hình 5.9: Admin lọc tin theo trạng thái, nhấn Phê duyệt (`APPROVED`) hoặc Từ chối (`REJECTED`) để cập nhật ngay vào bảng `properties` và kích hoạt email thông báo.*

### 10. Giao diện Quản lý người dùng, Danh mục & Báo cáo vi phạm (Admin)
![Hình 5.10: Quản lý tài khoản người dùng, danh mục BĐS và báo cáo vi phạm](docs/images/10-admin-users-categories-reports.png)
*Hình 5.10: Hỗ trợ khóa/mở khóa tài khoản người dùng, thêm/xóa danh mục bất động sản và xử lý các phản ánh vi phạm từ người dùng.*

## 5.3. Phân công công việc và đánh giá đóng góp nhóm

**Bảng 5.2:** Bảng phân công nhiệm vụ lập trình, viết báo cáo và đánh giá tỷ lệ hoàn thành của Nhóm 17 (Lớp `24TXTHG1`).

| STT | Họ và tên | MSSV | Phân hệ lập trình phụ trách | Phần báo cáo phụ trách | Tỷ lệ đóng góp |
| :-: | :--- | :-: | :--- | :--- | :-: |
| 1 | **Cao Minh Tiến** *(Nhóm trưởng)* | `2410060294` | Khởi tạo kiến trúc Spring Boot, Docker Compose, `SecurityConfig`, `DataSeeder`, tích hợp tổng thể, `GlobalExceptionHandler` & `Dockerfile` | Phần mở đầu, Chương 3 (Kiến trúc & CSDL), tổng hợp & rà soát toàn bộ báo cáo | **20%** |
| 2 | **Nguyễn Tuấn Kiệt** | `2410060260` | Thiết kế JPA Entities, Repositories, `PropertySpecification` (tìm kiếm động, phân trang), Trang chủ & Bản đồ số Leaflet | Chương 1 (Tổng quan & Cơ sở lý thuyết), Chương 4 (Mục 4.1, 4.2) | **20%** |
| 3 | **Lê Hoàng Huy** | `2410060274` | Luồng Môi giới (`/agent/properties`), `FileStorageService` (upload nhiều ảnh cục bộ & dự phòng Cloudinary), form chọn tọa độ bản đồ | Chương 2 (Phân tích yêu cầu & Sơ đồ Use Case), Đặc tả Use Case | **20%** |
| 4 | **Lê Minh Đạt** | `2410060273` | Tính năng tương tác: Yêu thích (`/favorites`), Đặt lịch xem nhà (`/appointments`, `/agent/appointments`), Tính khoản vay JS, Báo cáo vi phạm & `EmailService` | Chương 3 (Biểu đồ tuần tự, hoạt động & UI), Chương 5 (Mục 5.2) | **20%** |
| 5 | **Võ Xuân Hải** | `2410060259` | Phân hệ Quản trị (`/admin/dashboard` Chart.js, kiểm duyệt tin, quản lý user, danh mục, báo cáo) & viết kiểm thử tích hợp `WebIntegrationTests` | Chương 4 (Mục 4.3, 4.4), Chương 5 (Kịch bản kiểm thử), Chương 6 & Tài liệu tham khảo | **20%** |

---

# CHƯƠNG 6. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN

## 6.1. Đánh giá kết quả đạt được

Đối chiếu với mục tiêu đề ra ở Chương 1, nhóm đã hoàn thiện đầy đủ nền tảng web **PropHub** đáp ứng tốt yêu cầu học phần **Phát triển ứng dụng với J2EE**:
- Hoàn thành trọn vẹn 4 phân hệ người dùng (Khách vãng lai, `USER`, `AGENT`, `ADMIN`) với luồng nghiệp vụ khép kín từ đăng tin → kiểm duyệt → tìm kiếm/bản đồ → đặt lịch xem nhà → thống kê quản trị.
- Áp dụng đúng chuẩn kỹ thuật Spring Boot 3.4.5: tách biệt DTO/Entity, kiểm tra dữ liệu `@Valid`, lọc động bằng `JpaSpecificationExecutor`, bảo mật phân quyền `Spring Security 6`, kiểm tra quyền sở hữu ở tầng Service, gửi email bất đồng bộ `@Async` và kiểm thử tích hợp tự động bằng MockMvc.
- Hệ thống dễ cài đặt và chạy kiểm chứng nhờ `docker-compose.yml`, Maven Wrapper và `DataSeeder` tạo sẵn dữ liệu mẫu phong phú.

## 6.2. Những hạn chế còn tồn tại

- **Chưa có kênh trao đổi trực tuyến (Real-time Chat):** Người mua và môi giới hiện chỉ tương tác thông qua form đặt lịch xem nhà và số điện thoại/email hiển thị trên tin đăng.
- **Tọa độ bản đồ ở mức chọn thủ công:** Người đăng tin phải tự click chọn vị trí trên bản đồ Leaflet thay vì tự động chuyển đổi địa chỉ văn bản thành tọa độ (Geocoding tự động).
- **Xử lý hình ảnh ở mức cơ bản:** Ảnh tải lên hiện mới kiểm tra định dạng và dung lượng tối đa (10MB), chưa tự động nén kích thước hoặc tạo ảnh thu nhỏ (thumbnail) để tối ưu băng thông.

## 6.3. Hướng phát triển trong tương lai

1. **Nhắn tin thời gian thực (WebSocket / STOMP):** Tích hợp hộp thoại chat trực tiếp giữa khách hàng và môi giới ngay trên trang chi tiết bất động sản.
2. **Gợi ý bất động sản thông minh:** Xây dựng bộ gợi ý các tin tương đồng theo khu vực, mức giá và lịch sử xem/lưu yêu thích của người dùng.
3. **Tích hợp Geocoding & Nén ảnh đám mây:** Tự động gợi ý địa chỉ hành chính Việt Nam, tự định vị tọa độ và kích hoạt chế độ lưu trữ + tối ưu ảnh qua Cloudinary.
4. **Thanh toán gói tin nổi bật & Ứng dụng di động:** Mở rộng RESTful API từ tầng Service hiện có để phục vụ ứng dụng di động (Flutter/React Native) và tích hợp cổng thanh toán trực tuyến cho dịch vụ đẩy tin VIP.

---

# TÀI LIỆU THAM KHẢO

1. Spring Boot Reference Documentation (v3.4.x) — [https://docs.spring.io/spring-boot/index.html](https://docs.spring.io/spring-boot/index.html)
2. Spring Data JPA Reference Documentation (`JpaSpecificationExecutor`, `@EntityGraph`) — [https://docs.spring.io/spring-data/jpa/reference/](https://docs.spring.io/spring-data/jpa/reference/)
3. Spring Security 6 Reference Documentation — [https://docs.spring.io/spring-security/reference/](https://docs.spring.io/spring-security/reference/)
4. Thymeleaf Documentation & Thymeleaf Layout Dialect — [https://www.thymeleaf.org/documentation.html](https://www.thymeleaf.org/documentation.html)
5. Tailwind CSS Documentation — [https://tailwindcss.com/docs](https://tailwindcss.com/docs)
6. Leaflet.js Interactive Maps Library — [https://leafletjs.com/reference.html](https://leafletjs.com/reference.html)
7. Chart.js Documentation — [https://www.chartjs.org/docs/latest/](https://www.chartjs.org/docs/latest/)
8. MySQL 8.4 Reference Manual — [https://dev.mysql.com/doc/refman/8.4/en/](https://dev.mysql.com/doc/refman/8.4/en/)
9. Docker & Docker Compose Documentation — [https://docs.docker.com/](https://docs.docker.com/)
10. Giáo trình & bài giảng học phần *Phát triển ứng dụng với J2EE* — Trường Đại học Công nghệ TP. HCM (HUTECH).

---

> **Lưu ý khi hoàn thiện và xuất file PDF:**
> - Điền lại 2 mục đang đánh dấu giữ chỗ trên trang bìa/lời cảm ơn: `[Cập nhật tên Khoa]` và `[Cập nhật họ tên Giảng viên hướng dẫn]`.
> - Chụp 10 ảnh màn hình theo đúng tên tệp trong `docs/images/01-home.png` → `10-admin-users-categories-reports.png`.
> - Kiểm tra độ nét các sơ đồ Mermaid (Use Case, Kiến trúc, ERD, Sequence, State, Sitemap) khi xuất sang PDF và nhấn thử liên kết GitHub trước khi nộp bài.
