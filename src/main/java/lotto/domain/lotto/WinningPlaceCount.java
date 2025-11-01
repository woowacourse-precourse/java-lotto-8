package lotto.domain.lotto;

import lotto.domain.common.Money;
import lotto.domain.common.Quantity;

public record WinningPlaceCount(WinningPlace winningPlace, Quantity quantity) {
    public boolean isLast() {
        return winningPlace.isLast();
    }

    public Money calculateTotalAmount() {
        return winningPlace.calculateTotalAmount(quantity);
    }
}
