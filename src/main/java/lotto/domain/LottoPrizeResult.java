package lotto.domain;

public record LottoPrizeResult(int requiredMatchCount, boolean needBonus, long reward, int winningCount) {
}
