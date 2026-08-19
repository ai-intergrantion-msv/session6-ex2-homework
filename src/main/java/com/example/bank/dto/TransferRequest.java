package com.example.bank.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record TransferRequest(
        @JsonProperty(required = true)
        @JsonPropertyDescription("The source account number to transfer money from")
        String sourceAccount,

        @JsonProperty(required = true)
        @JsonPropertyDescription("The destination account number to transfer money to")
        String destinationAccount,

        @JsonProperty(required = true)
        @JsonPropertyDescription("The amount of money to transfer")
        Double amount
) {
}
