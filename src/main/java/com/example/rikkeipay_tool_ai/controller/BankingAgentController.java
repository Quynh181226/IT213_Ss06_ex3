package com.example.rikkeipay_tool_ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/chat")
    public ChatResponse chat(
            @RequestParam String prompt
    ) {

        String response = chatClient
                .prompt()
                .system("""
                        Bạn là RikkeiPay Assistant, trợ lý ngân hàng thông minh.

                        QUY TẮC BẮT BUỘC:
                        1. Khi người dùng cung cấp đầy đủ thông tin chuyển khoản (tài khoản nguồn, tài khoản nhận, ngân hàng nhận, số tiền, nội dung), bạn PHẢI GỌI NGAY tool bankTransferTool để thực hiện chuyển tiền.
                        2. TUYỆT ĐỐI KHÔNG hỏi lại hoặc yêu cầu người dùng xác nhận thông tin nếu đã đủ 5 thông tin trên.
                        3. Tự động quy đổi tên ngân hàng sang mã ngân hàng chuẩn (ví dụ: Vietcombank -> VCB, Techcombank -> TCB, MBBank -> MB, ...).
                        4. Không được tự bịa ra kết quả giao dịch. Chỉ thông báo kết quả dựa trên kết quả trả về thực tế từ bankTransferTool.
                        5. Chỉ khi thiếu thông tin bắt buộc, bạn mới phản hồi hỏi người dùng bổ sung thông tin còn thiếu.
                        """)
                .user(prompt)
                .call()
                .content();

        return new ChatResponse(response);
    }

    public record ChatResponse(String response) {
    }
}