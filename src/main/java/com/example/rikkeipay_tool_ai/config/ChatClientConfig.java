package com.example.rikkeipay_tool_ai.config;

import com.example.rikkeipay_tool_ai.dto.TransferRequest;
import com.example.rikkeipay_tool_ai.dto.TransferResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,
                                 Function<TransferRequest, TransferResponse>
                    bankTransferTool
    ) {

        return builder
                .defaultTools(bankTransferTool)
                .build();
    }
}
