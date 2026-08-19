package com.example.bank.dto;

public record TransferResponse(
        String status,
        String transactionId,
        String message
) {
}
