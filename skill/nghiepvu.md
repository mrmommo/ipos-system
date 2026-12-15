# ĐẶC TẢ QUY TRÌNH NGHIỆP VỤ
## Phần mềm quản lý cửa hàng tiện lợi

**Phiên bản:** 1.0
**Mục đích:** Làm tài liệu nền tảng cho phân tích yêu cầu, thiết kế cơ sở dữ liệu, Use Case, Activity Diagram và triển khai phần mềm.

---

## 1. Tổng quan hệ thống

### 1.1. Mục tiêu

Xây dựng phần mềm hỗ trợ vận hành cửa hàng tiện lợi, bao gồm:

- Quản lý tài khoản, nhân viên và phân quyền.
- Quản lý lịch làm việc, ca làm, chấm công và giao ca.
- Bán hàng tại quầy (POS), thu ngân và thanh toán.
- Quản lý nhập hàng, xuất kho, điều chuyển hàng từ kho lên kệ.
- Quản lý tồn kho, kiểm kê, hàng lỗi và hàng hết hạn.
- Chốt ca, đối soát tiền và lập báo cáo.

### 1.2. Vai trò tham gia

| Vai trò | Trách nhiệm chính |
|---|---|
| Chủ cửa hàng | Theo dõi hoạt động, doanh thu, lợi nhuận và báo cáo tổng thể |
| Quản lý cửa hàng | Phân ca, duyệt nghiệp vụ, kiểm soát tiền và hàng hóa |
| Quản lý ca | Điều hành hoạt động trong ca, xử lý sự cố và xác nhận bàn giao |
| Thu ngân | Bán hàng, nhận thanh toán, quản lý tiền trong ngăn kéo |
| Nhân viên bán hàng | Tư vấn, kiểm tra kệ, bổ sung hàng và hỗ trợ khách |
| Nhân viên kho | Nhận hàng, sắp xếp kho, soạn hàng và kiểm kê |
| Nhà cung cấp | Cung cấp hàng hóa theo đơn đặt hàng |

Một nhân viên có thể kiêm nhiệm nhiều vai trò tùy quy mô cửa hàng. Quyền thực hiện chức năng phải được phân quyền rõ ràng.

### 1.3. Khái niệm cần phân biệt

- **Ca làm việc (Shift):** Khung thời gian được cửa hàng thiết lập, ví dụ 06:00–14:00.
- **Phân công ca (Shift Assignment):** Việc gán một nhân viên vào một ca và một vị trí công việc.
- **Phiên làm việc (Work Session):** Lần làm việc thực tế của một nhân viên trong ca.
- **Phiên thu ngân (Cash Session):** Phiên quản lý tiền và giao dịch của một quầy thu ngân trong một khoảng thời gian.
- **Chốt ca:** Tổng hợp số liệu và đối soát tiền của phiên/ca.
- **Giao ca:** Bàn giao tiền, hàng hóa, thiết bị và công việc từ ca trước sang ca sau.
- **Xuất kho nội bộ:** Chuyển hàng từ vị trí kho sang vị trí kệ; không phải giao dịch bán hàng và không làm giảm tổng tồn cửa hàng.

---

## 2. Quy trình đăng nhập và phân quyền

**Mục tiêu:** Xác thực người dùng và giới hạn chức năng theo quyền được cấp.

**Actor:** Nhân viên, quản lý, chủ cửa hàng.

**Điều kiện trước:**
- Người dùng đã được tạo tài khoản.
- Tài khoản chưa bị khóa hoặc vô hiệu hóa.

**Luồng chính:**
1. Người dùng mở phần mềm.
2. Nhập tên đăng nhập và mật khẩu.
3. Hệ thống xác thực thông tin.
4. Hệ thống kiểm tra trạng thái tài khoản.
5. Hệ thống tải vai trò và quyền tương ứng.
6. Hệ thống hiển thị giao diện và chức năng phù hợp.

**Luồng thay thế / ngoại lệ:**
- Sai thông tin đăng nhập: thông báo lỗi, không tạo phiên đăng nhập.
- Tài khoản bị khóa: từ chối đăng nhập và hướng dẫn liên hệ quản lý.
- Tài khoản không có quyền truy cập chức năng: từ chối thao tác và ghi nhận sự kiện cần thiết.

**Kết quả sau:**
- Người dùng đăng nhập thành công hoặc bị từ chối.
- Lịch sử đăng nhập được ghi nhận theo chính sách hệ thống.

**Quy tắc nghiệp vụ:**
- Không dùng chung tài khoản thu ngân.
- Không cấp quyền quản trị mặc định cho nhân viên mới.
- Các thao tác nhạy cảm phải lưu người thực hiện, thời gian và nội dung thay đổi.

---

## 3. Quy trình quản lý lịch và ca làm việc

### 3.1. Tạo và phân công ca

**Mục tiêu:** Lập lịch làm việc và phân công nhân viên theo từng ca.

**Actor:** Quản lý cửa hàng.

**Điều kiện trước:**
- Danh sách nhân viên đã có trên hệ thống.
- Các vị trí công việc đã được cấu hình.

**Luồng chính:**
1. Quản lý mở chức năng quản lý lịch làm việc.
2. Chọn ngày hoặc khoảng thời gian cần lập lịch.
3. Tạo ca, nhập giờ bắt đầu và giờ kết thúc.
4. Chọn vị trí cần bố trí trong ca.
5. Gán nhân viên cho từng vị trí.
6. Kiểm tra trùng lịch và các quy định phân ca.
7. Lưu lịch làm việc.
8. Hệ thống thông báo lịch cho nhân viên.

**Luồng thay thế / ngoại lệ:**
- Nhân viên đã được phân vào ca trùng giờ: hệ thống cảnh báo và không cho lưu nếu vi phạm quy tắc.
- Thiếu nhân sự: quản lý có thể lưu lịch ở trạng thái chưa đủ người hoặc tiếp tục bổ sung.
- Thay đổi lịch đã công bố: lưu lịch sử thay đổi và thông báo nhân viên bị ảnh hưởng.

**Kết quả sau:** Lịch ca và danh sách nhân viên được phân công được lưu.

### 3.2. Bắt đầu ca làm việc

**Actor:** Nhân viên.

**Điều kiện trước:**
- Nhân viên có phân công hợp lệ hoặc được quản lý cho phép làm ca thay thế.
- Ca đang trong khoảng thời gian được phép bắt đầu.

**Luồng chính:**
1. Nhân viên đăng nhập.
2. Chọn ca được phân công.
3. Chọn chức năng bắt đầu ca.
4. Hệ thống kiểm tra lịch và trạng thái ca.
5. Hệ thống ghi nhận thời gian bắt đầu thực tế.
6. Phiên làm việc chuyển sang trạng thái đang làm việc.

**Ngoại lệ:**
- Không có phân công: yêu cầu quản lý xác nhận ngoại lệ.
- Đã bắt đầu ca: không tạo phiên làm việc trùng.
- Bắt đầu muộn: ghi nhận giờ thực tế và đánh dấu đi muộn theo quy định.

**Kết quả sau:** Phiên làm việc được mở.

---

## 4. Quy trình mở phiên thu ngân và nhận tiền đầu ca

**Mục tiêu:** Xác định số tiền ban đầu tại quầy để phục vụ thanh toán và đối soát cuối ca.

**Actor:** Thu ngân, quản lý ca.

**Điều kiện trước:**
- Thu ngân đã bắt đầu ca làm việc.
- Quầy thu ngân được phép hoạt động.
- Phiên thu ngân trước đã được đóng hoặc bàn giao theo quy định.

**Luồng chính:**
1. Thu ngân chọn quầy và chức năng mở phiên thu ngân.
2. Hệ thống hiển thị số tiền đầu ca dự kiến hoặc số tiền được bàn giao.
3. Thu ngân kiểm đếm tiền mặt thực tế.
4. Nhập số tiền theo từng mệnh giá hoặc tổng số tiền.
5. Quản lý ca xác nhận nếu quy trình cửa hàng yêu cầu.
6. Hệ thống lưu số tiền đầu ca, người giao, người nhận và thời gian.
7. Phiên thu ngân chuyển sang trạng thái đang mở.

**Ngoại lệ:**
- Tiền thực tế khác số tiền bàn giao: ghi nhận chênh lệch, yêu cầu giải trình hoặc xác nhận.
- Quầy đang có phiên thu ngân mở: không cho mở phiên mới nếu chưa xử lý phiên cũ.

**Kết quả sau:** Phiên thu ngân được mở và sẵn sàng ghi nhận giao dịch.

**Quy tắc nghiệp vụ:**
- Mỗi giao dịch tiền mặt phải gắn với một phiên thu ngân.
- Phân biệt tiền đầu ca với doanh thu phát sinh trong ca.
- Không tự động coi tiền đầu ca là doanh thu.

---

## 5. Quy trình bán hàng và thu ngân (POS)

**Mục tiêu:** Lập hóa đơn, thu tiền và ghi nhận doanh thu bán hàng.

**Actor:** Thu ngân, khách hàng.

**Điều kiện trước:**
- Thu ngân đã đăng nhập và có phiên thu ngân đang mở.
- Sản phẩm được kích hoạt để bán.
- Giá bán và chương trình khuyến mãi còn hiệu lực.

**Luồng chính:**

### 5.1. Tạo hóa đơn và thêm sản phẩm
1. Thu ngân chọn chức năng bán hàng.
2. Hệ thống tạo hóa đơn nháp.
3. Thu ngân quét mã vạch hoặc tìm sản phẩm.
4. Hệ thống kiểm tra sản phẩm và hiển thị tên, đơn giá, đơn vị tính, khuyến mãi.
5. Thu ngân nhập hoặc xác nhận số lượng.
6. Hệ thống thêm sản phẩm vào hóa đơn.
7. Lặp lại cho đến khi nhập đủ sản phẩm khách mua.

### 5.2. Tính tiền
1. Hệ thống tính thành tiền từng dòng.
2. Hệ thống áp dụng khuyến mãi hợp lệ.
3. Hệ thống tính tổng tiền phải thanh toán.
4. Thu ngân thông báo số tiền cho khách.

### 5.3. Thanh toán
1. Khách chọn phương thức thanh toán: tiền mặt, thẻ, chuyển khoản QR hoặc ví điện tử.
2. Với tiền mặt: thu ngân nhập số tiền khách đưa; hệ thống tính tiền thừa.
3. Với thanh toán điện tử: hệ thống gửi yêu cầu thanh toán tới đơn vị cung cấp dịch vụ.
4. Hệ thống nhận và xác minh kết quả giao dịch.
5. Chỉ khi thanh toán thành công, hóa đơn mới được xác nhận hoàn tất.

### 5.4. Hoàn tất
1. Hệ thống lưu hóa đơn và chi tiết hóa đơn.
2. Hệ thống ghi nhận thanh toán.
3. Hệ thống ghi nhận doanh thu vào phiên thu ngân tương ứng.
4. Hệ thống trừ tồn kho tại vị trí bán hàng hoặc vị trí tồn khả dụng theo mô hình kho.
5. Hệ thống in hoặc gửi hóa đơn cho khách.

**Luồng thay thế / ngoại lệ:**
- Không tìm thấy mã vạch: thu ngân tìm thủ công hoặc báo quản lý bổ sung sản phẩm.
- Sản phẩm ngừng kinh doanh hoặc bị khóa: không cho thêm vào hóa đơn.
- Số lượng bán vượt tồn khả dụng: cảnh báo và từ chối hoặc yêu cầu xử lý theo chính sách.
- Khách đổi ý trước thanh toán: xóa dòng hàng hoặc hủy hóa đơn nháp.
- Thanh toán điện tử thất bại: hóa đơn chưa được xác nhận thanh toán; cho phép thử lại hoặc chọn phương thức khác.
- Khách thanh toán thành công nhưng hệ thống chưa nhận kết quả: đưa giao dịch vào trạng thái chờ đối soát, tránh thu tiền lần hai.
- Hóa đơn đã hoàn tất: không sửa trực tiếp; dùng quy trình hủy/đổi trả có kiểm soát.

**Kết quả sau:** Hóa đơn hoàn tất, thanh toán được lưu và tồn kho được cập nhật nhất quán.

**Quy tắc nghiệp vụ:**
- Không ghi nhận doanh thu khi hóa đơn chưa thanh toán thành công.
- Không trừ kho hai lần khi nhận lại thông báo thanh toán trùng.
- Mỗi hóa đơn có mã duy nhất.
- Các thay đổi giá hoặc giảm giá ngoài quyền hạn phải được quản lý phê duyệt.

---

## 6. Quy trình hủy hóa đơn, đổi trả và hoàn tiền

**Mục tiêu:** Xử lý giao dịch bán hàng cần hủy hoặc hàng khách trả lại.

**Actor:** Thu ngân, quản lý, khách hàng.

**Điều kiện trước:**
- Có hóa đơn gốc đối với yêu cầu đổi trả sau bán.
- Người thao tác có quyền phù hợp.

**Luồng chính:**
1. Nhân viên tìm hóa đơn gốc.
2. Hệ thống hiển thị sản phẩm, số lượng, thời gian và phương thức thanh toán.
3. Nhân viên chọn sản phẩm và số lượng cần trả.
4. Kiểm tra điều kiện đổi trả theo chính sách cửa hàng.
5. Kiểm tra tình trạng hàng hóa.
6. Quản lý phê duyệt nếu trường hợp vượt quyền thu ngân.
7. Hệ thống lập phiếu trả hàng.
8. Xác định số tiền hoàn hoặc giá trị đổi hàng.
9. Thực hiện hoàn tiền theo phương thức được phép.
10. Cập nhật tồn kho theo tình trạng hàng.
11. Lưu người xử lý, người duyệt và lý do.

**Phân loại hàng trả:**
- Hàng đủ điều kiện bán lại: nhập về vị trí hàng bán được.
- Hàng lỗi hoặc hư hỏng: chuyển vị trí hàng lỗi/cách ly.
- Hàng hết hạn hoặc không đủ điều kiện: chờ xử lý hủy hoặc trả nhà cung cấp.

**Ngoại lệ:**
- Không tìm thấy hóa đơn: chuyển quản lý xem xét theo chính sách.
- Số lượng trả vượt số lượng đã mua: từ chối.
- Giao dịch hoàn tiền thất bại: ghi nhận trạng thái chờ xử lý, không đánh dấu hoàn tất.

**Kết quả sau:** Phiếu đổi trả và giao dịch hoàn tiền được lưu; tồn kho được cập nhật phù hợp.

---

## 7. Quy trình đặt hàng và nhập hàng vào kho

**Mục tiêu:** Bổ sung hàng hóa từ nhà cung cấp và ghi nhận hàng thực nhận.

**Actor:** Quản lý, nhân viên kho, nhà cung cấp.

### 7.1. Lập đơn đặt hàng
1. Quản lý kiểm tra tồn kho, tốc độ bán và nhu cầu.
2. Chọn nhà cung cấp.
3. Tạo đơn đặt hàng.
4. Thêm sản phẩm, số lượng dự kiến, giá dự kiến và thời gian giao.
5. Gửi đơn cho nhà cung cấp.
6. Lưu đơn ở trạng thái chờ giao hàng.

### 7.2. Tiếp nhận hàng
1. Nhà cung cấp giao hàng.
2. Nhân viên kho mở đơn đặt hàng liên quan.
3. Kiểm tra sản phẩm thực tế.
4. Quét mã vạch hoặc nhập mã sản phẩm.
5. Kiểm đếm số lượng thực nhận.
6. Kiểm tra bao bì, chất lượng và hạn sử dụng.
7. Ghi nhận số lô nếu sản phẩm cần quản lý theo lô.
8. So sánh số lượng thực nhận với đơn đặt hàng.

### 7.3. Xử lý sai lệch
- Thiếu hàng: ghi nhận số lượng thiếu.
- Thừa hàng: ghi nhận riêng và yêu cầu quản lý xác nhận.
- Hàng hỏng: lập danh sách hàng lỗi, không nhập vào tồn bán được.
- Hạn sử dụng không đạt yêu cầu: cách ly hoặc từ chối nhận theo chính sách.

### 7.4. Xác nhận nhập kho
1. Nhân viên lập phiếu nhập kho từ số lượng thực nhận.
2. Quản lý kiểm tra chứng từ và sai lệch.
3. Người có quyền phê duyệt phiếu nhập.
4. Hệ thống cập nhật tồn kho theo vị trí và lô hàng.
5. Hệ thống lưu nhà cung cấp, giá nhập, ngày nhập, hạn sử dụng và người thực hiện.
6. Đơn đặt hàng được cập nhật trạng thái: nhận đủ, nhận một phần hoặc hoàn tất.

**Ngoại lệ:**
- Không có đơn đặt hàng: chỉ cho nhập theo quy trình nhập ngoài kế hoạch và cần quyền phê duyệt.
- Phiếu đã xác nhận: không sửa trực tiếp; dùng phiếu điều chỉnh có lưu vết.

**Kết quả sau:** Hàng thực nhận được ghi nhận vào kho.

---

## 8. Quy trình xuất kho nội bộ và bổ sung hàng lên kệ

**Mục tiêu:** Chuyển hàng từ kho lưu trữ ra khu vực trưng bày để bán.

**Actor:** Nhân viên bán hàng, nhân viên kho, quản lý ca.

### 8.1. Kiểm tra kệ
1. Nhân viên kiểm tra từng khu vực/kệ.
2. Xác định sản phẩm đã hết hoặc thấp hơn mức tồn tối thiểu trên kệ.
3. Kiểm tra số lượng thực tế trên kệ.
4. Lập danh sách sản phẩm cần bổ sung.

### 8.2. Tạo yêu cầu bổ sung
1. Nhân viên mở chức năng bổ sung hàng.
2. Chọn khu vực/kệ nhận hàng.
3. Chọn sản phẩm và số lượng cần lấy.
4. Gửi yêu cầu đến kho.
5. Quản lý ca hoặc nhân viên kho xác nhận theo phân quyền.

### 8.3. Soạn hàng tại kho
1. Nhân viên kho nhận yêu cầu.
2. Kiểm tra tồn kho tại vị trí lưu trữ.
3. Chọn lô hàng phù hợp; ưu tiên FEFO (hạn dùng gần hơn được xuất trước) với hàng có hạn sử dụng.
4. Kiểm tra số lượng, tình trạng và hạn sử dụng.
5. Xác nhận số lượng thực xuất.
6. Lập phiếu xuất kho nội bộ.

### 8.4. Trưng bày lên kệ
1. Nhân viên chuyển hàng đến khu vực bán hàng.
2. Đối chiếu sản phẩm và số lượng với phiếu.
3. Sắp xếp đúng kệ và đúng vị trí.
4. Đưa hàng có hạn sử dụng gần hơn ra phía trước theo nguyên tắc FEFO.
5. Kiểm tra nhãn giá và tình trạng trưng bày.
6. Xác nhận số lượng đã lên kệ.

### 8.5. Hoàn tất
1. Hệ thống ghi nhận chuyển hàng từ vị trí kho sang vị trí kệ.
2. Cập nhật tồn kho từng vị trí.
3. Lưu phiếu, người yêu cầu, người soạn, người nhận và thời gian.
4. Đóng yêu cầu bổ sung hoặc ghi nhận số lượng còn thiếu.

**Ví dụ điều chuyển nội bộ:**

| Vị trí | Trước | Sau |
|---|---:|---:|
| Kho | 100 | 70 |
| Kệ | 20 | 50 |
| Tổng tồn cửa hàng | 120 | 120 |

**Quy tắc nghiệp vụ:**
- Xuất kho lên kệ không phải là bán hàng.
- Tổng tồn toàn cửa hàng không thay đổi khi chỉ điều chuyển vị trí.
- Không cho xuất vượt tồn tại vị trí nguồn.
- Nếu lấy ít hơn yêu cầu, phải ghi nhận số lượng thực tế và lý do.
- Hàng hết hạn/hỏng không được đưa lên kệ bán.

---

## 9. Quy trình kiểm kê hàng hóa

**Mục tiêu:** Đối chiếu tồn kho thực tế với số liệu hệ thống.

**Actor:** Quản lý, nhân viên kho, nhân viên kiểm kê.

**Điều kiện trước:**
- Có đợt kiểm kê được tạo.
- Phạm vi và người kiểm kê được phân công.

**Luồng chính:**
1. Quản lý tạo đợt kiểm kê.
2. Chọn phạm vi: toàn cửa hàng, kho, khu vực hoặc kệ.
3. Phân công nhân viên.
4. Hệ thống tạo danh sách mặt hàng cần kiểm kê.
5. Nhân viên đếm thực tế hoặc quét mã vạch.
6. Nhập số lượng theo từng vị trí và lô nếu cần.
7. Hệ thống so sánh số thực tế với số liệu sổ sách.
8. Hiển thị chênh lệch thừa/thiếu.
9. Nhân viên kiểm đếm lại các mặt hàng chênh lệch.
10. Quản lý xem xét nguyên nhân và xác nhận kết quả.
11. Lập phiếu điều chỉnh tồn kho.
12. Hệ thống cập nhật tồn sau khi phiếu điều chỉnh được duyệt.

**Ngoại lệ:**
- Không xác định được sản phẩm: ghi nhận mặt hàng chưa định danh để xử lý.
- Có giao dịch phát sinh trong lúc kiểm kê: áp dụng quy tắc khóa phạm vi kiểm kê hoặc tính đến giao dịch phát sinh theo thời điểm chốt dữ liệu.
- Chênh lệch lớn: yêu cầu kiểm kê lại và phê duyệt cấp cao hơn.

**Kết quả sau:** Đợt kiểm kê được đóng; chênh lệch và điều chỉnh có lịch sử.

**Quy tắc nghiệp vụ:**
- Không tự động điều chỉnh tồn ngay khi nhập kết quả đếm.
- Lưu số lượng trước điều chỉnh, số lượng thực tế, chênh lệch, lý do và người duyệt.

---

## 10. Quy trình xử lý hàng hỏng, hàng hết hạn và hàng cận hạn

**Mục tiêu:** Ngăn hàng không đủ điều kiện bán tiếp tục được trưng bày hoặc bán ra.

**Actor:** Nhân viên bán hàng, nhân viên kho, quản lý.

**Luồng chính:**
1. Nhân viên phát hiện hàng hỏng, hết hạn hoặc cận hạn.
2. Quét mã sản phẩm và chọn lô hàng nếu có.
3. Nhập số lượng, tình trạng và vị trí phát hiện.
4. Ghi chú và đính kèm ảnh nếu cần.
5. Tạo phiếu ghi nhận hàng cần xử lý.
6. Chuyển hàng sang khu vực cách ly.
7. Quản lý kiểm tra và phê duyệt hướng xử lý.
8. Chọn phương án: trả nhà cung cấp, hủy, giảm giá theo chính sách hoặc xử lý khác được phép.
9. Lập phiếu xuất/điều chỉnh tương ứng.
10. Hệ thống cập nhật tồn và lưu lịch sử.

**Quy tắc nghiệp vụ:**
- Hàng hết hạn không được bán.
- Hàng chờ xử lý phải được tách khỏi tồn bán được.
- Cảnh báo cận hạn cần dựa trên số ngày cấu hình theo nhóm hàng.
- Việc hủy hàng phải có người duyệt và chứng từ.

---

## 11. Quy trình chốt ca và đối soát thu ngân

**Mục tiêu:** Tổng kết hoạt động bán hàng và đối chiếu tiền thực tế với số liệu hệ thống.

**Actor:** Thu ngân, quản lý ca.

**Điều kiện trước:**
- Phiên thu ngân đang mở.
- Các giao dịch đang xử lý đã được hoàn tất hoặc đưa vào trạng thái chờ xử lý rõ ràng.

### 11.1. Yêu cầu chốt ca
1. Thu ngân chọn chức năng chốt ca.
2. Hệ thống kiểm tra phiên thu ngân.
3. Hệ thống kiểm tra hóa đơn nháp, giao dịch thanh toán chờ và giao dịch chưa đối soát.
4. Thu ngân xử lý các giao dịch còn tồn đọng hoặc ghi nhận bàn giao xử lý.

### 11.2. Tổng hợp số liệu
Hệ thống tổng hợp:
- Số lượng hóa đơn.
- Tổng tiền hàng.
- Tổng giảm giá/khuyến mãi.
- Doanh thu theo phương thức thanh toán.
- Tổng tiền mặt thu được.
- Tổng tiền hoàn trả.
- Các khoản thu/chi khác.
- Tiền đầu ca.
- Các giao dịch hủy và điều chỉnh liên quan.

### 11.3. Kiểm đếm tiền mặt
1. Thu ngân kiểm đếm tiền mặt thực tế trong ngăn kéo.
2. Nhập số tiền thực tế vào hệ thống.
3. Hệ thống tính số tiền mặt dự kiến.
4. Hệ thống tính chênh lệch.

**Công thức tham khảo:**

`Tiền dự kiến cuối ca = Tiền đầu ca + Tiền mặt thu từ bán hàng - Tiền mặt hoàn trả + Thu khác - Chi khác`

`Chênh lệch = Tiền thực tế - Tiền dự kiến`

Lưu ý: Tiền thanh toán bằng thẻ, QR hoặc ví điện tử không được cộng vào số tiền mặt trong ngăn kéo.

### 11.4. Xử lý chênh lệch
- Chênh lệch bằng 0: ghi nhận khớp.
- Chênh lệch dương: ghi nhận thừa tiền.
- Chênh lệch âm: ghi nhận thiếu tiền.
- Có chênh lệch: thu ngân nhập giải trình; quản lý kiểm tra và xác nhận.

### 11.5. Lập và duyệt báo cáo
1. Hệ thống tạo báo cáo chốt ca.
2. Thu ngân kiểm tra và gửi báo cáo.
3. Quản lý ca kiểm tra số liệu và giải trình.
4. Quản lý xác nhận hoặc trả lại để kiểm tra.
5. Khi được duyệt, phiên thu ngân chuyển sang trạng thái đã chốt/đóng.
6. Hệ thống lưu báo cáo và khóa các thao tác thông thường trên phiên đã chốt.

**Ngoại lệ:**
- Còn giao dịch điện tử chờ xác nhận: không chốt hoàn tất hoặc chốt với trạng thái chờ đối soát theo chính sách.
- Tiền thực tế không khớp: cho phép gửi báo cáo kèm giải trình; không tự sửa số liệu giao dịch.
- Quản lý từ chối: phiên vẫn ở trạng thái chờ xử lý.
- Cần điều chỉnh sau chốt: tạo nghiệp vụ điều chỉnh riêng, có quyền phê duyệt và lưu vết; không sửa lịch sử gốc.

**Kết quả sau:** Báo cáo chốt ca được lưu; phiên thu ngân được đóng hoặc chuyển trạng thái chờ xử lý.

---

## 12. Quy trình giao ca và nhận ca

**Mục tiêu:** Bàn giao hoạt động cửa hàng giữa hai ca, đảm bảo ca mới tiếp tục công việc liên tục.

**Actor:** Nhân viên ca cũ, nhân viên ca mới, quản lý ca.

### 12.1. Chuẩn bị giao ca
1. Nhân viên ca cũ kiểm tra các công việc đang thực hiện.
2. Kiểm tra hóa đơn và giao dịch còn tồn đọng.
3. Thực hiện chốt phiên thu ngân theo quy trình.
4. Kiểm tra tiền mặt và chứng từ cần bàn giao.
5. Kiểm tra tình trạng hàng hóa, kệ, kho và thiết bị.
6. Ghi nhận hàng thiếu, hàng lỗi, hàng cận hạn và sự cố.
7. Ghi chú công việc chưa hoàn thành.

### 12.2. Lập phiếu bàn giao
1. Nhân viên ca cũ tạo phiếu bàn giao.
2. Hệ thống tự điền thông tin ca, nhân viên, thời gian và báo cáo chốt ca liên quan.
3. Nhân viên ghi số tiền bàn giao và các tài sản/thiết bị liên quan.
4. Nhập danh sách vấn đề tồn đọng.
5. Gửi phiếu cho nhân viên ca mới.

### 12.3. Nhận bàn giao
1. Nhân viên ca mới mở phiếu bàn giao.
2. Kiểm tra tiền, chứng từ, thiết bị và tình trạng cửa hàng.
3. Đối chiếu số tiền thực nhận với số tiền bàn giao.
4. Ghi nhận sai lệch nếu có.
5. Xác nhận nhận bàn giao hoặc từ chối kèm lý do.
6. Quản lý ca xử lý các trường hợp bất đồng hoặc chênh lệch.
7. Hệ thống lưu người giao, người nhận, thời gian và trạng thái.

**Ngoại lệ:**
- Không có nhân viên ca mới: quản lý hoặc người được ủy quyền nhận bàn giao.
- Có chênh lệch tiền/tài sản: lập ghi nhận sai lệch, không tự động sửa số liệu chốt ca.
- Ca mới không đồng ý nhận: phiếu chuyển trạng thái cần xử lý và báo quản lý.

**Kết quả sau:** Phiếu bàn giao được xác nhận; trách nhiệm vận hành được chuyển sang ca mới.

---

## 13. Quy trình quản lý chi tiền và thu/chi phát sinh

**Mục tiêu:** Kiểm soát các khoản tiền phát sinh ngoài giao dịch bán hàng.

**Actor:** Thu ngân, quản lý ca, quản lý cửa hàng.

**Ví dụ:** Chi mua vật tư nhỏ, chi vận chuyển được duyệt, thu khoản phải thu theo quy định.

**Luồng chính:**
1. Nhân viên chọn chức năng thu/chi phát sinh.
2. Chọn loại giao dịch thu hoặc chi.
3. Nhập số tiền, lý do và thông tin liên quan.
4. Đính kèm chứng từ nếu cần.
5. Gửi yêu cầu phê duyệt.
6. Quản lý kiểm tra và duyệt/từ chối.
7. Nếu được duyệt, hệ thống ghi nhận giao dịch vào phiên thu ngân.
8. Giao dịch được tính trong đối soát cuối ca.

**Quy tắc nghiệp vụ:**
- Không ghi nhận khoản chi không có lý do.
- Giao dịch vượt hạn mức phải được cấp có thẩm quyền duyệt.
- Thu/chi phát sinh phải tách biệt doanh thu bán hàng.

---

## 14. Quy trình báo cáo và theo dõi hoạt động

**Mục tiêu:** Cung cấp thông tin để chủ cửa hàng và quản lý ra quyết định.

**Actor:** Chủ cửa hàng, quản lý.

**Luồng chính:**
1. Người dùng chọn loại báo cáo.
2. Chọn khoảng thời gian, ca, nhân viên hoặc nhóm sản phẩm.
3. Hệ thống truy xuất dữ liệu theo quyền.
4. Hệ thống tổng hợp và hiển thị báo cáo.
5. Người dùng xem chi tiết hoặc xuất báo cáo.

**Nhóm báo cáo đề xuất:**
- Doanh thu theo ngày, tuần, tháng và ca.
- Doanh thu theo phương thức thanh toán.
- Số lượng hóa đơn và giá trị đơn hàng trung bình.
- Sản phẩm bán chạy/chậm.
- Lợi nhuận gộp theo dữ liệu giá vốn.
- Tồn kho theo sản phẩm và vị trí.
- Hàng sắp hết, hàng cận hạn và hàng hết hạn.
- Lịch sử nhập/xuất/điều chuyển.
- Chênh lệch kiểm kê.
- Báo cáo chốt ca và chênh lệch tiền.
- Hiệu suất làm việc theo nhân viên.

**Quy tắc nghiệp vụ:**
- Báo cáo phải phân biệt doanh thu, tiền thực thu và lợi nhuận.
- Người dùng chỉ xem dữ liệu thuộc phạm vi quyền.
- Báo cáo đã chốt phải dựa trên dữ liệu đã xác nhận; điều chỉnh sau đó phải thể hiện riêng.

---

## 15. Luồng vận hành tổng thể trong ngày

1. Quản lý kiểm tra lịch và phân công nhân viên.
2. Nhân viên đến cửa hàng, đăng nhập và bắt đầu ca.
3. Thu ngân nhận tiền đầu ca và mở phiên thu ngân.
4. Nhân viên kiểm tra cửa hàng, kho và hàng trên kệ.
5. Nhân viên bổ sung hàng từ kho lên kệ khi cần.
6. Thu ngân tiếp nhận khách, tạo hóa đơn và thanh toán.
7. Nhân viên kho tiếp nhận hàng nhập hoặc xử lý yêu cầu xuất kho nội bộ.
8. Nhân viên kiểm tra hàng lỗi, hàng cận hạn và vệ sinh khu vực.
9. Cuối ca, thu ngân tổng hợp giao dịch và chốt phiên thu ngân.
10. Nhân viên ca cũ lập phiếu bàn giao.
11. Nhân viên ca mới kiểm tra và xác nhận nhận bàn giao.
12. Quản lý theo dõi báo cáo, xử lý chênh lệch và sự cố.
13. Ca cuối ngày thực hiện quy trình đóng cửa theo quy định cửa hàng.

---

## 16. Các quy tắc nghiệp vụ tổng quát

1. Nhân viên phải đăng nhập bằng tài khoản cá nhân.
2. Không bán hàng bằng phiên thu ngân chưa được mở.
3. Một phiên thu ngân không được có nhiều người chịu trách nhiệm nếu không có cơ chế phân quyền và ghi nhận rõ ràng.
4. Chỉ ghi nhận doanh thu khi giao dịch thanh toán được xác nhận thành công.
5. Mỗi hóa đơn, phiếu nhập, phiếu xuất, phiếu kiểm kê và phiếu điều chỉnh phải có mã duy nhất.
6. Mọi biến động tồn kho phải có nguồn nghiệp vụ và lịch sử người thực hiện.
7. Điều chuyển từ kho lên kệ không làm thay đổi tổng tồn cửa hàng.
8. Không xuất vượt số lượng tồn khả dụng tại vị trí nguồn.
9. Hàng hết hạn hoặc bị khóa chất lượng không được bán.
10. Ưu tiên FEFO đối với sản phẩm có hạn sử dụng.
11. Không tự động điều chỉnh tồn kho khi chưa duyệt kết quả kiểm kê.
12. Không sửa trực tiếp hóa đơn hoặc phiên đã chốt; sử dụng nghiệp vụ điều chỉnh có kiểm soát.
13. Chênh lệch tiền phải được ghi nhận và giải trình.
14. Giao ca và chốt ca là hai nghiệp vụ khác nhau, dù có thể được kết hợp trong một quy trình giao diện.
15. Các thao tác nhạy cảm phải lưu người thực hiện, thời gian, lý do và người phê duyệt.
16. Các cập nhật liên quan đến thanh toán và tồn kho phải được xử lý nhất quán, tránh ghi nhận một phần.

---

## 17. Đề xuất phân hệ phần mềm

| STT | Phân hệ | Chức năng chính |
|---:|---|---|
| 1 | Tài khoản và phân quyền | Đăng nhập, vai trò, quyền truy cập |
| 2 | Nhân sự và lịch làm | Nhân viên, lịch ca, phân công, chấm công |
| 3 | Quản lý ca | Bắt đầu ca, theo dõi ca, giao ca |
| 4 | Thu ngân và POS | Hóa đơn, giỏ hàng, thanh toán, đổi trả |
| 5 | Quản lý tiền | Mở phiên, tiền đầu ca, thu/chi, chốt ca |
| 6 | Sản phẩm | Danh mục, mã vạch, giá, đơn vị tính |
| 7 | Nhà cung cấp và mua hàng | Nhà cung cấp, đơn đặt hàng |
| 8 | Kho | Nhập kho, xuất kho, tồn kho, lô và hạn sử dụng |
| 9 | Trưng bày | Vị trí kệ, yêu cầu bổ sung, điều chuyển nội bộ |
| 10 | Kiểm kê và hàng lỗi | Kiểm kê, điều chỉnh, cách ly, hủy hàng |
| 11 | Báo cáo | Doanh thu, tồn kho, chốt ca, hiệu suất |

### 17.1. Phạm vi triển khai theo giai đoạn

**Giai đoạn 1 – Nghiệp vụ cốt lõi**
- Đăng nhập và phân quyền.
- Quản lý sản phẩm.
- Bán hàng và thanh toán.
- Quản lý ca làm.
- Mở phiên thu ngân, chốt ca và giao ca.

**Giai đoạn 2 – Nghiệp vụ kho**
- Nhà cung cấp và đặt hàng.
- Nhập kho.
- Xuất kho nội bộ và bổ sung hàng lên kệ.
- Kiểm kê.
- Quản lý hàng lỗi và hạn sử dụng.

**Giai đoạn 3 – Nghiệp vụ nâng cao**
- Khuyến mãi.
- Đổi trả nâng cao.
- Cảnh báo tồn thấp và cận hạn.
- Báo cáo doanh thu, lợi nhuận và hiệu suất.
- Theo dõi lịch sử và kiểm soát sai lệch nâng cao.

---

## 18. Đề xuất mô hình dữ liệu ban đầu

| Bảng | Nội dung |
|---|---|
| `users` | Tài khoản đăng nhập |
| `roles` | Vai trò |
| `permissions` | Quyền chức năng |
| `user_roles` | Vai trò của tài khoản |
| `employees` | Hồ sơ nhân viên |
| `shifts` | Ca làm việc được cấu hình |
| `shift_assignments` | Phân công nhân viên vào ca |
| `work_sessions` | Phiên làm việc thực tế |
| `cash_sessions` | Phiên thu ngân |
| `cash_transactions` | Thu/chi tiền mặt |
| `shift_handover` | Phiếu giao nhận ca |
| `shift_handover_items` | Chi tiết bàn giao |
| `shift_reports` | Báo cáo chốt ca |
| `products` | Sản phẩm |
| `categories` | Danh mục sản phẩm |
| `suppliers` | Nhà cung cấp |
| `purchase_orders` | Đơn đặt hàng |
| `purchase_order_items` | Chi tiết đơn đặt hàng |
| `goods_receipts` | Phiếu nhập kho |
| `goods_receipt_items` | Chi tiết phiếu nhập |
| `goods_issues` | Phiếu xuất kho |
| `goods_issue_items` | Chi tiết phiếu xuất |
| `locations` | Kho, khu vực, kệ |
| `inventory_balances` | Tồn hiện tại theo sản phẩm/vị trí/lô |
| `inventory_transactions` | Lịch sử biến động tồn |
| `product_batches` | Lô hàng và hạn sử dụng |
| `sales` | Hóa đơn bán hàng |
| `sale_items` | Chi tiết hóa đơn |
| `payments` | Giao dịch thanh toán |
| `returns` | Phiếu đổi trả |
| `return_items` | Chi tiết đổi trả |
| `stocktakes` | Đợt/phiếu kiểm kê |
| `stocktake_items` | Chi tiết kiểm kê |
| `stock_adjustments` | Phiếu điều chỉnh tồn |
| `audit_logs` | Nhật ký thao tác quan trọng |

**Lưu ý thiết kế:** Nên quản lý tồn kho theo sản phẩm, vị trí và lô hàng khi cần theo dõi hạn sử dụng. Không nên chỉ lưu một trường `quantity` duy nhất trong bảng `products`. Số tồn tổng hợp có thể được tính từ các bản ghi tồn theo vị trí hoặc được lưu dạng số dư có cơ chế đối soát.

---

## 19. Định hướng kỹ thuật triển khai

Nếu xây dựng bằng Spring Boot và React, có thể chia backend thành các module:

- `auth`: xác thực và phân quyền.
- `employee`: nhân viên và phân công.
- `shift`: ca làm, phiên làm việc và giao ca.
- `cashier`: phiên thu ngân, tiền đầu ca, thu/chi và chốt ca.
- `sales`: hóa đơn, chi tiết hóa đơn, thanh toán và đổi trả.
- `product`: sản phẩm, danh mục và mã vạch.
- `supplier`: nhà cung cấp và đơn đặt hàng.
- `inventory`: nhập, xuất, điều chuyển, kiểm kê và tồn kho.
- `report`: báo cáo và thống kê.
- `audit`: nhật ký thao tác.

Các nghiệp vụ có nhiều bước cập nhật dữ liệu, đặc biệt là thanh toán và trừ tồn kho, cần được thiết kế có transaction, kiểm soát giao dịch lặp và xử lý lỗi. Với thanh toán qua bên thứ ba, nên có trạng thái chờ xác nhận và cơ chế đối soát thay vì giả định phản hồi luôn đến ngay lập tức.

---

## 20. Các tài liệu có thể phát triển tiếp

Từ đặc tả nghiệp vụ này, có thể tiếp tục xây dựng:

1. Tài liệu SRS chi tiết cho từng chức năng.
2. Use Case Diagram tổng thể và đặc tả từng Use Case.
3. Activity Diagram cho bán hàng, nhập kho, bổ sung kệ, giao ca và chốt ca.
4. ERD và thiết kế cơ sở dữ liệu quan hệ.
5. Sequence Diagram cho các luồng bán hàng và thanh toán.
6. Danh sách API cho backend.
7. Ma trận phân quyền theo vai trò.
8. Bộ test case cho từng nghiệp vụ.

---

**Kết thúc tài liệu.**
