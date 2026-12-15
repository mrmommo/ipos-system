# HƯỚNG DẪN CHẠY BACKEND VÀ DATABASE BẰNG DOCKER

Tài liệu này hướng dẫn chạy backend Spring Boot và SQL Server bằng hai Docker Compose riêng.

## 1. Yêu cầu

- Docker Desktop đã cài đặt và đang chạy.
- Docker Compose v2 (`docker compose`).
- PowerShell hoặc terminal hỗ trợ lệnh Docker.
- Máy có thể tải image Docker từ internet.

Không cần cài Java hoặc Maven trên máy chủ vì Docker sẽ build backend trong container.

## 2. Cấu trúc liên quan

Từ thư mục gốc `ipos-system`:

```text
ipos-system/
|-- backend/
|   |-- Dockerfile
|   `-- .dockerignore
|-- infra/
|   `-- database/
|       |-- Dockerfile
|       |-- docker-entrypoint.sh
|       `-- init.sql
|-- docker-compose.db.yml
|-- docker-compose.backend.yml
|-- .env.example
`-- skill/
    `-- howtorun.md
```

Các Compose file sẽ tạo riêng:

- `db`: image SQL Server custom của project, chứa `init.sql`.
- `backend`: build và chạy Spring Boot.
- `sqlserver_data`: volume lưu dữ liệu SQL Server.

Script `init.sql` tạo database duy nhất `ipos`. Backend kết nối tới database này.

## 3. Chuẩn bị biến môi trường

Mở PowerShell tại thư mục gốc `ipos-system`, sau đó chạy:

```powershell
Copy-Item .env.example .env
```

Nội dung mặc định của `.env.example`:

```dotenv
DB_PASSWORD=Yourpass111
SQLSERVER_PORT=1433
BACKEND_PORT=8080
```

Có thể đổi các giá trị:

- `DB_PASSWORD`: mật khẩu tài khoản `sa` của SQL Server.
- `SQLSERVER_PORT`: cổng SQL Server trên máy chủ.
- `BACKEND_PORT`: cổng backend trên máy chủ.

Mật khẩu SQL Server phải đủ mạnh. Không commit file `.env` lên Git.

## 4. Build và chạy từng phần

Từ thư mục gốc `ipos-system`:

```powershell
docker compose -f docker-compose.db.yml up --build -d
docker compose -f docker-compose.backend.yml up --build -d
```

Thứ tự chạy:

1. Build và chạy database.
2. Chờ SQL Server khỏe mạnh (`healthy`).
3. Build và chạy backend trên network dùng chung.

## 5. Kiểm tra hệ thống

### 5.1. Xem trạng thái container

```powershell
docker compose -f docker-compose.db.yml ps
docker compose -f docker-compose.backend.yml ps
```

Kết quả mong đợi:

- `db`: trạng thái `Up (healthy)`.
- `backend`: trạng thái `Up`.

### 5.2. Kiểm tra backend

Mở trình duyệt:

```text
http://localhost:8080
```

Hoặc gọi endpoint sản phẩm:

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/products" -UseBasicParsing
```

Nếu backend có Spring Security mặc định, endpoint có thể trả `401 Unauthorized`. Đây là phản hồi hợp lệ cho biết backend đang chạy.

Nếu cần kiểm tra bằng curl:

```powershell
curl http://localhost:8080/api/products
```

### 5.3. Kiểm tra database

SQL Server được mở tại:

```text
localhost:1433
```

Thông tin kết nối:

- Username: `sa`
- Password: giá trị `DB_PASSWORD` trong `.env`
- Database: `ipos`

Nếu đổi `SQLSERVER_PORT` trong `.env`, dùng cổng mới thay cho `1433`.

## 6. Xem log

Xem log tất cả service:

```powershell
docker compose -f docker-compose.db.yml logs
docker compose -f docker-compose.backend.yml logs
```

Xem log theo service:

```powershell
docker compose -f docker-compose.db.yml logs db
docker compose -f docker-compose.backend.yml logs backend
```

Theo dõi log backend liên tục:

```powershell
docker compose -f docker-compose.backend.yml logs -f backend
```

## 7. Dừng hệ thống

Dừng nhưng giữ dữ liệu database:

```powershell
docker compose -f docker-compose.backend.yml down
docker compose -f docker-compose.db.yml down
```

Lần chạy sau, dữ liệu trong volume `sqlserver_data` vẫn được giữ.

## 8. Xóa dữ liệu database

Chỉ dùng khi muốn reset toàn bộ database:

```powershell
docker compose -f docker-compose.db.yml down -v
```

Lệnh này xóa container, network và volume `sqlserver_data`.

## 9. Chạy lại sau khi sửa code

Nếu sửa source backend:

```powershell
docker compose -f docker-compose.backend.yml up --build -d
```

Nếu muốn build lại toàn bộ:

```powershell
docker compose -f docker-compose.db.yml up --build -d
docker compose -f docker-compose.backend.yml up --build -d
```

Nếu thay đổi `pom.xml`, Docker build sẽ tải lại dependency cần thiết.

## 10. Chạy backend ngoài Docker nhưng dùng SQL Server Docker

Chỉ chạy database:

```powershell
docker compose -f docker-compose.db.yml up -d
```

Chờ database healthy:

```powershell
docker compose -f docker-compose.db.yml ps db
```

Database được tạo tự động bởi entry point của image `ipos-system-db`.

Backend chạy ngoài Docker có thể dùng:

```text
DB_URL=jdbc:sqlserver://localhost:1433;databaseName=ipos;encrypt=true;trustServerCertificate=true
DB_USERNAME=sa
DB_PASSWORD=<giá trị DB_PASSWORD trong .env>
```

Lưu ý: khi backend chạy trong Docker Compose, `DB_URL` dùng hostname `db`, không dùng `localhost`.

## 11. Xử lý lỗi thường gặp

### 11.1. Port đã được sử dụng

Lỗi thường có dạng `port is already allocated`.

Sửa trong `.env`:

```dotenv
SQLSERVER_PORT=11433
BACKEND_PORT=18080
```

Sau đó chạy lại:

```powershell
docker compose -f docker-compose.db.yml up --build -d
docker compose -f docker-compose.backend.yml up --build -d
```

### 11.2. SQL Server chưa sẵn sàng

Chạy database trước backend và chờ DB ở trạng thái `healthy`. Nếu backend vẫn lỗi:

```powershell
docker compose -f docker-compose.db.yml logs db
docker compose -f docker-compose.backend.yml logs backend
docker compose -f docker-compose.db.yml ps
docker compose -f docker-compose.backend.yml ps
```

Kiểm tra `db` phải ở trạng thái `healthy`.

### 11.3. Database không được tạo

Kiểm tra:

```powershell
docker compose -f docker-compose.db.yml logs db
```

Nếu log báo lỗi khi chạy `init.sql`, kiểm tra mật khẩu và quyền truy cập SQL Server.

Chạy lại init:

```powershell
docker compose -f docker-compose.db.yml restart db
```

### 11.4. Backend không kết nối database

Kiểm tra:

```powershell
docker compose -f docker-compose.backend.yml logs backend
```

Các điểm cần xác nhận:

- `DB_URL` trỏ tới `db:1433`.
- `DB_USERNAME` là `sa`.
- `DB_PASSWORD` giống mật khẩu của service `db`.
- Database `ipos` đã được tạo.

### 11.5. Build backend lỗi Maven

Chạy build trực tiếp để xem chi tiết:

```powershell
docker compose -f docker-compose.backend.yml build backend
docker compose -f docker-compose.backend.yml logs backend
```

Nếu lỗi source hoặc dependency, sửa code/pom rồi build lại.

### 11.6. Docker Desktop chưa chạy

Khởi động Docker Desktop rồi kiểm tra:

```powershell
docker info
```

Nếu lệnh báo lỗi kết nối Docker daemon, chờ Docker Desktop hoàn tất khởi động.

## 12. Kiểm tra nhanh sau khi chạy

```powershell
docker compose -f docker-compose.db.yml ps
docker compose -f docker-compose.backend.yml ps
docker compose -f docker-compose.backend.yml logs --tail=100 backend
Invoke-WebRequest -Uri "http://localhost:8080/api/products" -UseBasicParsing
```

Nếu `docker compose -f docker-compose.backend.yml ps` cho thấy backend `Up`, `docker compose -f docker-compose.db.yml ps` cho thấy SQL Server `healthy`, và HTTP trả `401` hoặc `200`, hệ thống Docker đang hoạt động đúng.
