package com.ss8_bai03.dto;

import com.ss8_bai03.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawDto {

    @NotNull(message = "Số tiền rút không được để trống")
    @Min(value = 50000, message = "Số tiền rút tối thiểu là 50.000 VNĐ")
    @MultipleOfTenThousand(message = "Máy ATM không hỗ trợ mệnh giá lẻ, vui lòng nhập bội số của 10.000 VNĐ")
    private Long withdrawAmount;

    public WithdrawDto() {
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
