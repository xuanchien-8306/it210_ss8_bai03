PHẦN 1 — Phân tích & Thiết kế
1. Input / Output
   Input
   withdrawAmount: Long
   Có thể nhận các giá trị:
   null (bẫy)
   âm 
   < 50.000
   không chia hết cho 10.000
   Output
   Hợp lệ → cho phép xử lý tiếp
   Không hợp lệ → trả lỗi validation (BindingResult / Exception)

2. Thiết kế giải pháp
    Tạo annotation custom:
    @MultipleOfTenThousand

    Mục tiêu:
    Kiểm tra: % 10000 == 0
    Không viết logic trong Controller

3. Nguyên tắc quan trọng (Best Practice)
    Trong Bean Validation:
    Validator KHÔNG xử lý null
    Null phải giao cho: @NotNull
    Validator của bạn chỉ xử lý khi có giá trị

4. Pseudocode (logic Validator)
function isValid(value):
   if value == null:
       return true   // để @NotNull xử lý

   if value < 50000:
       return false

   if value % 10000 != 0:
       return false
   return true