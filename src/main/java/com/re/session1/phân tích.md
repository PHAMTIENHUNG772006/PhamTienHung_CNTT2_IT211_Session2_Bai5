

Phần 1 phân tích :
Phần 1 – Phân tích Logic Thiết kế Web Service “Thần Đèn”
1. Thiết kế API Endpoints cho 3 Điều Ước

Để mô phỏng “3 điều ước”, mỗi điều ước sẽ được biểu diễn bằng một API endpoint riêng, sử dụng các HTTP Methods phù hợp với bản chất thao tác.

Điều ước 1 – Tạo một vật phẩm thần kỳ

Endpoint: POST /api/genie/wish/item
Mục đích: Tạo ra một vật phẩm theo tên mà người dùng yêu cầu.

Ví dụ request

{
"itemName": "Magic Lamp"
}

Lý do dùng POST

POST được sử dụng khi tạo mới tài nguyên.
Server sinh ra kết quả mới sau mỗi lần gọi.
Điều ước 2 – Thay đổi trạng thái vật phẩm

Endpoint: PUT /api/genie/wish/status/{id}
Mục đích: Cập nhật trạng thái của vật phẩm (ví dụ: NEW, ENCHANTED, USED).

Ví dụ request

{
"status": "ENCHANTED"
}

Lý do dùng PUT

PUT được sử dụng khi cập nhật toàn bộ trạng thái của một tài nguyên đã tồn tại.
Nếu gọi nhiều lần với cùng dữ liệu thì kết quả vẫn như nhau (idempotent).
Điều ước 3 – Nhận lời tiên tri ngẫu nhiên

Endpoint: GET /api/genie/wish/fortune
Mục đích: Trả về một thông điệp dự đoán hoặc lời khuyên.

Lý do dùng GET

GET được sử dụng để truy xuất dữ liệu mà không thay đổi trạng thái hệ thống (ngoại trừ việc tiêu hao 1 lượt ước).
Xem lịch sử điều ước

Endpoint: GET /api/genie/history
Mục đích: Truy xuất toàn bộ lịch sử các điều ước đã được thực hiện hoặc bị từ chối.