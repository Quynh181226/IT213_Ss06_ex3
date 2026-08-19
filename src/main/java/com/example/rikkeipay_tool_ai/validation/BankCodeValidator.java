package com.example.rikkeipay_tool_ai.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

public class BankCodeValidator
        implements ConstraintValidator<ValidBankCode, String> {

    private static final Set<String> VALID_BANK_CODES = Set.of(
            "VCB", "VIETCOMBANK",
            "TCB", "TECHCOMBANK",
            "MB", "MBBANK",
            "ACB",
            "BIDV",
            "VIB",
            "VPB", "VPBANK",
            "TPB", "TPBANK",
            "AGR", "AGRIBANK",
            "CTG", "VIETINBANK"
    );

    @Override
    public boolean isValid(
            String bankCode,
            ConstraintValidatorContext context
    ) {

        if (bankCode == null || bankCode.isBlank()) {
            return true;
        }

        return VALID_BANK_CODES.contains(
                bankCode.trim().toUpperCase()
        );
    }
}