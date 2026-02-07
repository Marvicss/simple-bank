package com.simple_bank.src.modules.wallet.DTO;

import java.math.BigDecimal;

public record WalletTransferDTO(
        Long payee,
        Long payer,
        BigDecimal amount
) {
}
