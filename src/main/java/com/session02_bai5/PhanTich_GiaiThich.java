package com.session02_bai5;

public class PhanTich_GiaiThich {
}



// BÀI TẬP 5: PHẦN 1 - PHÂN TÍCH LOGIC WEB SERVICE "THẦN ĐÈN"


// 1. THIẾT KẾ CÁC API ENDPOINTS (3 ĐIỀU ƯỚC ỨNG VỚI 3 HTTP METHODS)
// - Điều ước 1 (Xin đồ vật mới): Dùng POST /api/genie/wishes/items
//   + Logic: Tạo ra một tài sản mới (Ví dụ: body truyền lên xin một chiếc xe).
// - Điều ước 2 (Nâng cấp đồ vật hiện tại): Dùng PUT /api/genie/wishes/items/{id}
//   + Logic: Cập nhật dữ liệu (Ví dụ: Nâng cấp chiếc xe id=1 thành xe mạ vàng).
// - Điều ước 3 (Xin kiến thức/Lời tiên tri): Dùng GET /api/genie/wishes/fortune
//   + Logic: Chỉ lấy dữ liệu ngẫu nhiên từ Server mà không thay đổi hệ thống.

// 2. LỰA CHỌN HTTP STATUS CODES (GIAO TIẾP VỚI CLIENT)
// - Thành công:
//   + 201 Created: Dành riêng cho POST (Đã tạo xong đồ vật mới).
//   + 200 OK: Dành cho GET và PUT (Đã xử lý thành công).
// - Lỗi hết lượt ước (Limit exceeded):
//   + 403 Forbidden: Thần đèn từ chối thẳng thừng vì đã xài hết 3 lượt.
// - Lỗi vi phạm quy tắc (Business Logic Error):
//   + 400 Bad Request: Dữ liệu gửi lên sai (Ví dụ: POST thiếu tên đồ vật muốn ước).
//   + 422 Unprocessable Entity: Lỗi logic (Ví dụ: Xin thêm điều ước -> Thần đèn
//     không chắp nhận loại điều ước này, dù format JSON vẫn đúng).

// 3. LƯU TRỮ VÀ TRUY XUẤT LỊCH SỬ (QUẢN LÝ TRẠNG THÁI)
// - Quản lý số lượt ước (State): Sử dụng biến `private static int wishCount = 0;`
//   ở tầng Service. Mỗi lần 1 API phía trên được gọi, tăng biến này lên 1.
// - Lưu trữ lịch sử: Tạo class `WishLog` (chứa loại điều ước, trạng thái, thời gian).
//   Tạo một `private static List<WishLog> historyList = new ArrayList<>();` để
//   lưu tạm trên RAM (In-memory storage).
// - Truy xuất lịch sử: Tạo thêm một API Endpoint GET /api/genie/history để
//   đọc và trả về toàn bộ danh sách `historyList` này cho Client kiểm tra.
