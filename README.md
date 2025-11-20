# 📒 SQLite Notes App  
Ứng dụng ghi chú công việc đơn giản sử dụng **SQLite** – Android Studio (Java)

---

## 📱 Giới thiệu

SQLite Notes là ứng dụng giúp người dùng:
- Thêm công việc
- Chỉnh sửa công việc
- Xóa công việc
- Lưu trữ dữ liệu bằng **SQLite**  
- Giao diện trực quan, hiện đại, hỗ trợ tiếng Việt đầy đủ

Ứng dụng được xây dựng theo yêu cầu bài tập phần **SQLite** trong môn Android.

---

## 🛠️ Công nghệ sử dụng
- **Java**
- **Android Studio**
- **SQLite**
- **Custom Dialog XML**
- **ListView + Custom Adapter**

---

## 📂 Cấu trúc thư mục dự án

SQLiteNotes/
│── app/
│── docs/
│ └── screenshots/
│ ├── anh_01.png
│ ├── anh_02.png
│ ├── anh_03.png
│ └── anh_04.png
│── build.gradle.kts
│── settings.gradle.kts
│── README.md ← (file bạn đang đọc)

yaml
Copy code

---

## 📸 Giao diện ứng dụng

### Màn hình danh sách công việc
<img src="docs/screenshots/anh_01.png" width="320">

### Thêm Notes
<img src="docs/screenshots/anh_02.png" width="320">

### Cập nhật Notes
<img src="docs/screenshots/anh_03.png" width="320">

### Xóa Notes
<img src="docs/screenshots/anh_04.png" width="320">

---

## 🧩 Chức năng chính

### ✔️ 1. Thêm công việc
- Nhập tên công việc vào dialog
- Bấm **THÊM NOTES**
- Dữ liệu được lưu vào SQLite

### ✔️ 2. Chỉnh sửa công việc
- Nhấn icon ✏️ để chỉnh sửa
- Hỗ trợ tiếng Việt có dấu (Telex / Gboard)

### ✔️ 3. Xóa công việc
- Hiển thị cảnh báo trước khi xóa

### ✔️ 4. Đếm số công việc
- Hiển thị ngay trên giao diện

---

## 🗄️ Cấu trúc Database

### Bảng **Notes**

| Cột | Kiểu dữ liệu | Ý nghĩa |
|-----|--------------|---------|
| id  | INTEGER PRIMARY KEY AUTOINCREMENT | ID tự tăng |
| name | TEXT | Tên công việc |

---

## 🚀 Cách chạy dự án
1. Clone repo về máy:
```bash
git clone https://github.com/YueLouis/SQLiteNotes.git
```
2. Mở bằng Android Studio

3. Run app trên máy ảo hoặc thiết bị thật
