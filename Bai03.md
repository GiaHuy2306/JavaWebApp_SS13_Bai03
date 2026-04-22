### 1. Tại sao thiếu CascadeType.ALL lại gây ra lỗi trên?

Tại vì nó chỉ save Prescription, không tự save PrescriptionDetail

=> Detail chưa có Id, chưa tồn tại bản ghi tương ứng trong db nhưng lại bị tham chiếu

### 2. Tại sao nên dùng FetchType.LAZY cho danh sách chi tiết thuốc?

Nếu dùng Eager:
    
    Mỗi lần lấy một đơn thuốc sẽ load luôn toàn bộ chi tiết
    
    Nếu nhiều chi tiết sẽ rất nặng

Nếu dùng Lazy:
    
    Chỉ load khi cần
    
    Tối ưu

### 3. Sơ đồ luồng session.save(prescription)

Prescription (cha) -> List<PrescriptionDetail> (con) 

-> Hibernate xử lí:
1. Nhận prescription
2. Thấy cascade = all
3. duyệt detail
4. insert prescription
5. insert detail

-> Database:
- prescriptions id = 1

prescription_details
- id = 1, prescription_id = 1
- id = 2, prescription_id = 2
