Input / Output

Input: withdrawAmount (long)

Output:

Hợp lệ: cho phép xử lý tiếp

Không hợp lệ: trả về lỗi validation

Thiết kế giải pháp

Sử dụng Custom Annotation kết hợp với ConstraintValidator để xử lý validation.

Annotation (ví dụ: @MultipleOfTenThousand):
Định nghĩa một annotation tùy chỉnh để áp dụng lên field cần kiểm tra.

Validator:
Chứa toàn bộ logic kiểm tra:
Số tiền tối thiểu, điều kiện bội số , giá trị âm

Sơ đồ logic

Bắt đầu kiểm tra (value):

1. Nếu value là null:

    Trả về: True
      (Để @NotNull xử lý riêng – đúng Best Practice)

2. Nếu value < 0:

   Trả về: False
      (Không cho phép số tiền âm)

3. Nếu value < 50,000:

   Trả về: False
      (Không đạt mức tối thiểu)

4. Nếu value % 10,000 ≠ 0:

   Trả về: False
      (Không phải bội số của 10,000)

5.  Ngược lại:
    Trả về: TRUE

Kết thúc