# BÀI 3: MCP TOOL CALLING DEFENSE VÀ PARAMETER VALIDATION CHO LOGISTICS AGENT

## 📌 1. Lớp Kiểm Soát Tham Số MCP Tool (`LogisticsToolDefenseService`)
- **Vấn đề**: Khi AI Agent gọi MCP Tool với các tham số truyền từ phía người dùng (Prompt-driven tool call), nguy cơ tham số bị biến dạng hoặc chứa mã độc SQL/Script là rất cao.
- **Giải pháp Phòng vệ**:
  1. Kiểm tra Null & Blank.
  2. Xác thực định dạng mã vận đơn bắt buộc khớp với Regex `^RKX-\d{8}-\d{4}$`.
  3. Từ chối thực thi ngay tại lớp Validator trước khi gửi câu lệnh tới cơ sở dữ liệu.
