package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_WINNING_NUMBER_EMPTY;

import java.util.Map;

public record LottoResult(Map<Rank, Integer> winningCounts, double totalReturnRate) {
    public LottoResult {
        validate(winningCounts);
    }

    private static void validate(Map<Rank, Integer> winningCounts) {
        if (winningCounts == null) {
            throw new IllegalArgumentException(INVALID_WINNING_NUMBER_EMPTY.toString());
        }
    }

}
