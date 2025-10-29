package lotto.domain.lotto;

import lotto.domain.common.Money;
import lotto.domain.common.Quantity;

import java.math.BigDecimal;
import java.util.Arrays;

public enum WinningPlace {
    FIRST_PLACE("6개 일치 (2,000,000,000원)", 6, Money.from(BigDecimal.valueOf(2_000_000_000))),
    SECOND_PLACE("5개 일치, 보너스 볼 일치 (30,000,000원)", 6, Money.from(BigDecimal.valueOf(30_000_000))) {
        @Override
        public boolean matches(int matchCount, int matchedCountWithBonusNumber) {
            return super.matches(matchedCountWithBonusNumber, matchCount);
        }
    },
    THIRD_PLACE("5개 일치 (1,500,000원)", 5, Money.from(BigDecimal.valueOf(1_500_000))),
    FOURTH_PLACE("4개 일치 (50,000원)", 4, Money.from(BigDecimal.valueOf(50_000))),
    FIFTH_PLACE("3개 일치 (5,000원)", 3, Money.from(BigDecimal.valueOf(5_000))),
    LAST_PLACE(null, 0, null);
    private final String message;
    private final int matchedCount;
    private final Money money;

    WinningPlace(String message, int matchedCount, Money money) {
        this.message = message;
        this.matchedCount = matchedCount;
        this.money = money;
    }

    public static WinningPlace findByMatchedNumber(MatchCount matchCount) {
        return Arrays.stream(values())
                .filter(winningPlace -> winningPlace.matches(matchCount.countMatch(), matchCount.countMatchIncludeBonusNumber()))
                .findFirst()
                .orElse(WinningPlace.LAST_PLACE);
    }

    public Money calculateTotalAmount(Quantity quantity) {
        return this.money.mul(quantity);
    }

    public boolean matches(int matchCount, int matchedCountWithBonusNumber) {
        return this.matchedCount == matchCount;
    }

    public boolean isLastPlace() {
        return this == LAST_PLACE;
    }

    public String getMessage() {
        return message;
    }

    public Money getMoney() {
        return money;
    }
}
