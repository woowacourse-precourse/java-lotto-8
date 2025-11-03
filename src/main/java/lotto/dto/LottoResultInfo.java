package lotto.dto;

public record LottoResultInfo(
        int matchCount,
        int rankCount,
        boolean requiredBonus,
        int prize,
        long totalPrize
) {
}

