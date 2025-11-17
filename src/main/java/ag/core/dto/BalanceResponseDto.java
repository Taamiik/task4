package ag.core.dto;

import java.math.BigDecimal;

public record BalanceResponseDto(String accountNumber, BigDecimal balance) {
}
