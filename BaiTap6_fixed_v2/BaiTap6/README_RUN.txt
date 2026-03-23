SMARTSTORE - PHIÊN BẢN KHÔNG DÙNG DATABASE

Tài khoản đăng nhập:
- Admin: admin / admin123
- User: user1 / user123

Điểm đã sửa:
- Bỏ hoàn toàn MySQL/JPA, dùng dữ liệu trong code.
- Giữ chức năng đăng nhập với Spring Security.
- Admin thêm/sửa/xóa sản phẩm được.
- User/Admin xem sản phẩm, thêm giỏ hàng, cập nhật giỏ, đặt hàng, xem lịch sử đơn.
- Giao diện đã làm mới với file CSS: src/main/resources/static/css/style.css

Cách chạy ở máy của bạn:
1. Mở project BaiTap6
2. Chạy trong PowerShell/CMD:
   .\mvnw spring-boot:run
   hoặc
   .\mvnw clean package
3. Mở trình duyệt: http://localhost:8080/login

Lưu ý:
- Trong môi trường đóng này tôi không thể tải dependency Maven từ internet nên không build jar hoàn chỉnh ngay trong container.
- Source đã được chỉnh để không cần database và sẵn sàng build ở máy có Maven Wrapper truy cập internet bình thường.
