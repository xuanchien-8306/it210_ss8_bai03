package com.ss8_bai03.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public void initialize(MultipleOfTenThousand constraintAnnotation) {
        // Có thể lấy các giá trị thiết lập từ Annotation tại đây nếu cần
    }

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        // [QUAN TRỌNG]: Bẫy dữ liệu null
        // Nếu giá trị là null, Validator này sẽ cho qua (return true).
        // Lý do: Việc bắt lỗi null là trách nhiệm của @NotNull. Tránh việc báo 2 lỗi trùng lặp.
        if (value == null) {
            return true;
        }

        // Logic chính: Kiểm tra chia hết cho 10.000
        return value % 10000 == 0;
    }
}