package com.example.rikkeipay_tool_ai.config;

import com.example.rikkeipay_tool_ai.dto.TransferRequest;
import com.example.rikkeipay_tool_ai.dto.TransferResponse;
import com.example.rikkeipay_tool_ai.dto.TransferStatus;

import org.springframework.ai.tool.annotation.Tool;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

public class BankTransferFunction
        implements Function<TransferRequest, TransferResponse> {

    private static final BigDecimal DEFAULT_BALANCE =
            new BigDecimal("1000000");

    @Override
    @Tool(name = "bankTransferTool", description = "Thực hiện giao dịch chuyển tiền ngân hàng giữa các tài khoản")
    public TransferResponse apply(TransferRequest request) {

        System.out.println(
                "[BANK TRANSFER TOOL] Bắt đầu xử lý..."
        );

        System.out.println(
                "[BANK TRANSFER TOOL] Tài khoản nguồn: "
                        + request.senderAccountId()
        );

        System.out.println(
                "[BANK TRANSFER TOOL] Tài khoản nhận: "
                        + request.receiverAccountNumber()
        );

        System.out.println(
                "[BANK TRANSFER TOOL] Ngân hàng: "
                        + request.bankCode()
        );

        System.out.println(
                "[BANK TRANSFER TOOL] Số tiền: "
                        + request.amount()
                        + " VND"
        );

        if (request.amount().compareTo(DEFAULT_BALANCE) > 0) {

            System.out.println(
                    "[BANK TRANSFER TOOL] FAILED - "
                            + "Số dư không đủ"
            );

            return new TransferResponse(
                    null,
                    TransferStatus.FAILED,
                    "Số dư tài khoản không đủ. "
                            + "Số dư hiện tại: "
                            + DEFAULT_BALANCE
                            + " VND"
            );
        }

        String transactionId =
                "TXN-" + UUID.randomUUID();

        System.out.println(
                "[BANK TRANSFER TOOL] SUCCESS - "
                        + transactionId
        );

        return new TransferResponse(
                transactionId,
                TransferStatus.SUCCESS,
                "Chuyển khoản thành công"
        );
    }
}