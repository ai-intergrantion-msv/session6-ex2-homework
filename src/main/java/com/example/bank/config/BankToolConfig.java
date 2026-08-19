package com.example.bank.config;

import com.example.bank.dto.TransferRequest;
import com.example.bank.dto.TransferResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankToolConfig {

    private static final double MOCK_BALANCE = 10000.0;

    @Bean
    @Description("Thực hiện chuyển khoản ngân hàng. Hàm này kiểm tra số dư, trừ tiền và trả về trạng thái giao dịch. " +
                 "Đầu vào bao gồm tài khoản nguồn, tài khoản đích và số tiền cần chuyển.")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            System.out.println(">>> [Core Banking] Đang xử lý yêu cầu chuyển khoản từ: " 
                    + request.sourceAccount() + " đến: " + request.destinationAccount() 
                    + " với số tiền: " + request.amount());

            if (request.amount() <= 0) {
                return new TransferResponse("FAILED", null, "Số tiền chuyển phải lớn hơn 0");
            }

            if (MOCK_BALANCE >= request.amount()) {
                String transactionId = UUID.randomUUID().toString();
                System.out.println(">>> [Core Banking] Chuyển khoản thành công! Transaction ID: " + transactionId);
                return new TransferResponse("SUCCESS", transactionId, "Chuyển khoản thành công");
            } else {
                System.out.println(">>> [Core Banking] Giao dịch thất bại: Số dư không đủ.");
                return new TransferResponse("FAILED", null, "Số dư tài khoản không đủ để thực hiện giao dịch");
            }
        };
    }
}
