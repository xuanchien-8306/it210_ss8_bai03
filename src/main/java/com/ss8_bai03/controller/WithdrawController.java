package com.ss8_bai03.controller;

import com.ss8_bai03.dto.WithdrawDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class WithdrawController {

    // 1. Hiển thị màn hình rút tiền
    @GetMapping("/fintech/withdraw")
    public String showWithdrawForm(Model model) {
        model.addAttribute("withdrawDto", new WithdrawDto());
        return "withdraw-form";
    }

    // 2. Xử lý logic khi khách hàng bấm Rút tiền
    @PostMapping("/fintech/withdraw")
    public String processWithdrawal(
            @Valid @ModelAttribute("withdrawDto") WithdrawDto withdrawDto,
            BindingResult bindingResult) {

        // Nếu có bất kỳ lỗi nào (nhập null, số âm, hoặc không phải bội số 10k)
        if (bindingResult.hasErrors()) {
            return "withdraw-form"; // Trả lại trang form kèm thông báo lỗi đỏ
        }

        // Nếu hợp lệ: Gọi Service trừ tiền trong DB, bắn API sang ngân hàng...
        System.out.println("Tiến hành rút: " + withdrawDto.getWithdrawAmount() + " VNĐ");

        return "redirect:/fintech/success";
    }

    // 3. Màn hình báo thành công
    @GetMapping("/fintech/success")
    public String showSuccessPage() {
        return "withdraw-success";
    }
}