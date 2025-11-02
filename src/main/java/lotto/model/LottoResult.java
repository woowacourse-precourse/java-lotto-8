package lotto.model;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.function.BiPredicate;

public enum LottoResult {
    LOSE(new BigDecimal(0), 0, MatchBonusCondition.IGNORE),
    FIFTH(new BigDecimal(5_000), 3, MatchBonusCondition.IGNORE),
    FOURTH(new BigDecimal(50_000), 4, MatchBonusCondition.IGNORE),
    THIRD(new BigDecimal(1_500_000), 5, MatchBonusCondition.NOT_MATCH),
    SECOND(new BigDecimal(30_000_000), 5, MatchBonusCondition.MATCH),
    FIRST(new BigDecimal(2_000_000_000), 6, MatchBonusCondition.IGNORE);

    private final BigDecimal prize;
    private final int sameCount;
    private final MatchBonusCondition matchBonusCondition;

    LottoResult(BigDecimal prize, int sameCount, MatchBonusCondition matchBonusCondition) {
        this.prize = prize;
        this.sameCount = sameCount;
        this.matchBonusCondition = matchBonusCondition;
    }

    public static LottoResult getResult(LottoWinningNumber winningNumber, Lotto lotto) {
        return Arrays.stream(values())
                .filter(result -> result.isSameCount(winningNumber, lotto))
                .filter(result -> result.isBonusMatchConditionMet(winningNumber, lotto))
                .findFirst()
                .orElse(LOSE);
    }

    private boolean isSameCount(LottoWinningNumber winningNumber, Lotto lotto) {
        return this.sameCount == winningNumber.getSameNumberCount(lotto);
    }

    private boolean isBonusMatchConditionMet(LottoWinningNumber winningNumber, Lotto lotto) {
        return this.matchBonusCondition.test(winningNumber, lotto);
    }

    public BigDecimal getPrize() {
        return prize;
    }

    public BigDecimal getTotalPrize(int count) {
        return prize.multiply(BigDecimal.valueOf(count));
    }

    public int getSameCount() {
        return sameCount;
    }

    // 내부 Enum - 보너스 번호 매칭 조건 정의
    private enum MatchBonusCondition {
        MATCH(LottoWinningNumber::matchesBonusNumber),
        NOT_MATCH((winningNumber, lotto) -> !winningNumber.matchesBonusNumber(lotto)),
        IGNORE((winningNumber, lotto) -> true);

        private final BiPredicate<LottoWinningNumber, Lotto> predicate;

        MatchBonusCondition(BiPredicate<LottoWinningNumber, Lotto> predicate) {
            this.predicate = predicate;
        }

        public boolean test(LottoWinningNumber winningNumber, Lotto lotto) {
            return predicate.test(winningNumber, lotto);
        }
    }
}
