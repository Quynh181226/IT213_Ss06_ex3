package com.example.rikkeipay_tool_ai.config;

import com.example.rikkeipay_tool_ai.dto.TransferRequest;
import com.example.rikkeipay_tool_ai.dto.TransferResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class BankingToolConfig {

    @Bean
    public Function<TransferRequest, TransferResponse>
    bankTransferTool() {

        return new BankTransferFunction();
    }
}