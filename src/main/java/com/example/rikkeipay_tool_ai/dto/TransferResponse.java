package com.example.rikkeipay_tool_ai.dto;

public record TransferResponse(
        String transactionId,
        TransferStatus status,
        String message
) {
}
