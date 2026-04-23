# Phần 1 - Phân tích

## 1. Vì sao xảy ra lỗi?

* Khi không dùng Transaction, Hibernate/JDBC chạy ở chế độ **auto-commit**
* Mỗi câu lệnh `update` được commit ngay lập tức

→ Quy trình:

* Bước 1: `order.setStatus("CANCELLED")` → **đã lưu vào DB**
* Bước 2: xảy ra lỗi (ví dụ `productId = null`) → dừng

⇒ Không có cơ chế rollback → dữ liệu không đồng bộ

---

## 2. Hậu quả

* Đơn hàng đã bị hủy (CANCELLED)
* Nhưng **không hoàn kho sản phẩm**

→ Gây sai lệch dữ liệu:

* Tồn kho bị thiếu
* Báo cáo sai
* Có thể mất doanh thu do hết hàng giả

---

## 3. Kết luận

Không dùng Transaction → các bước không còn tính "nguyên tử"
→ Dễ gây lỗi dữ liệu nghiêm trọng khi một bước thất bại
