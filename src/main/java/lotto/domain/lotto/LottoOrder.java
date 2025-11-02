package lotto.domain.lotto;

import java.util.List;
import java.util.Map;
import lotto.domain.numberpicker.NumberPicker;
import lotto.domain.winning.WinningRank;
import lotto.domain.winning.WinningResult;
import lotto.exception.InvalidPurchaseAmountException;

public class LottoOrder {
    private static final Integer LOTTO_PRICE = 1000;

    private final Lottos lottos;
    private final Integer purchaseAmount;

    public LottoOrder(Integer purchaseAmount, NumberPicker numberPicker) {
        validate(purchaseAmount);
        Integer count = purchaseAmount / LOTTO_PRICE;
        this.purchaseAmount = purchaseAmount;
        this.lottos = new Lottos(count, numberPicker);
    }

    private void validate(Integer purchaseAmount) {
        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new InvalidPurchaseAmountException();
        }
    }

    public WinningResult getWinningResult(List<Integer> winningNumbers, Integer bonusNumber) {
        Map<WinningRank, Long> winningResult = lottos.getWinningResult(winningNumbers, bonusNumber);
        return new WinningResult(purchaseAmount, winningResult);
    }

    @Override
    public String toString() {
        return lottos.size() + "개를 구매했습니다.\n" + lottos;
    }
}
