package org.example.ss8_bai3.dto;

import jakarta.validation.constraints.NotNull;
import org.example.ss8_bai3.validator.MultipleOfTenThousand;

public class WithdrawDto {
    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}