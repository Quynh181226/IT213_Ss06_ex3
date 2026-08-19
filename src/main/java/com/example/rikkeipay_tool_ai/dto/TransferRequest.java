package com.example.rikkeipay_tool_ai.dto;

import com.example.rikkeipay_tool_ai.validation.ValidBankCode;
import org.springframework.ai.tool.annotation.ToolParam;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record TransferRequest(
        @ToolParam(description = "ID tài khoản nguồn, ví dụ: ACC-123")
        @NotBlank(message = "ID tài khoản nguồn không được để trống")
        String senderAccountId,

        @ToolParam(description = "Số tài khoản người nhận, ví dụ: 987654321")
        @NotBlank(message = "Số tài khoản người nhận không được để trống")
        @Size(
                min = 6,
                max = 20,
                message = "Số tài khoản người nhận phải từ 6 đến 20 ký tự"
        )
        String receiverAccountNumber,

        @ToolParam(description = "Mã ngân hàng nhận (VCB, TCB, MB, ACB, BIDV, VIB, VPB, TPB, ...)")
        @NotBlank(message = "Mã ngân hàng không được để trống")
        @ValidBankCode
        String bankCode,

        @ToolParam(description = "Số tiền cần chuyển (VND), ví dụ: 500000")
        @NotNull(message = "Số tiền không được null")
        @DecimalMin(
                value = "10000.00",
                inclusive = false,
                message = "Số tiền chuyển phải lớn hơn 10.000 VND"
        )
        BigDecimal amount,

        @ToolParam(description = "Nội dung chuyển khoản")
        @Size(
                max = 255,
                message = "Nội dung chuyển khoản không được vượt quá 255 ký tự"
        )
        String description
) {

}
