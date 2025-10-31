package lotto.domain.lotto;

import lotto.domain.common.Money;
import lotto.domain.common.Quantity;

import java.math.BigDecimal;
import java.util.Arrays;

public enum WinningPlace {
    FIRST(6, 6, Money.from(2_000_000_000)),
    SECOND(5, 6, Money.from(30_000_000)) {
        @Override
        public boolean matches(int matchCount, int matchedCountWithBonusNumber) {
            return super.matches(matchedCountWithBonusNumber, matchCount);
        }
    },
    THIRD(4, 5, Money.from(1_500_000)),
    FOURTH(3, 4, Money.from(50_000)),
    FIFTH(2, 3, Money.from(5_000)),
    LAST(0, 0, Money.zero()) {
        @Override
        public boolean isLast() {
            return true;
        }
    };
    private final int code;
    private final int matchedCount;
    private final Money money;

    WinningPlace(int code, int matchedCount, Money money) {
        this.code = code;
        this.matchedCount = matchedCount;
        this.money = money;
    }

    public static WinningPlace findByMatchedNumber(MatchCount matchCount) {
        return Arrays.stream(values())
                .filter(winningPlace -> winningPlace.matches(matchCount.countMatch(), matchCount.countMatchIncludeBonusNumber()))
                .findFirst()
                .orElse(WinningPlace.LAST);
    }

    public Money calculateTotalAmount(Quantity quantity) {
        return this.money.mul(quantity);
    }

    public boolean matches(int matchCount, int matchedCountWithBonusNumber) {
        return this.matchedCount == matchCount;
    }

    public int getCode() {
        return code;
    }

    public boolean isLast() {
        return false;
    }
}
