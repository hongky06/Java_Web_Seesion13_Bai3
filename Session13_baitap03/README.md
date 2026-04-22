# Phần 1 – Phân tích Cascade & Fetch

## Vì sao thiếu CascadeType.ALL gây lỗi?

Lỗi:
TransientObjectException: object references an unsaved transient instance

Nguyên nhân:

- Prescription có chứa List<PrescriptionDetail>
- Nhưng khi gọi save(prescription)
- Hibernate CHỈ lưu Prescription
- Không tự lưu các PrescriptionDetail bên trong

→ Các object detail vẫn là "transient" (chưa có trong DB)
→ Hibernate không biết xử lý → crash

---

## Vai trò của CascadeType.ALL

```java
cascade = CascadeType.ALL