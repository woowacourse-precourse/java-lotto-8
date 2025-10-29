package lotto.dto;

public record LottoResultResponseDto(
        int match3Count,
        int match4Count,
        int match5Count,
        int matchBonusCount,
        int match6Count,
        double profitRate
) {
    public static LottoResultResponseDto of(
            int match3,
            int match4,
            int match5,
            int bonus,
            int match6,
            double profit
    ) {
        return new LottoResultResponseDto(match3, match4, match5, bonus, match6, profit);
    }
}
