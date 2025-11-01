package lotto.service;

import static lotto.constant.LottoPolicy.LOTTO_COUNT;
import static lotto.constant.LottoPolicy.MAX_NUMBER;
import static lotto.constant.LottoPolicy.MIN_NUMBER;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResults;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.util.NumberUtils;
import lotto.util.RandomUtils;

public class LottoService {

    public List<Lotto> buyLotto(String amount) {
        PurchaseAmount purchaseAmount = PurchaseAmount.of(amount);
        int ticketCount = purchaseAmount.getTicketCount();

        List<Lotto> purchasedLottos = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            List<Integer> numbers = RandomUtils.generateUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_COUNT);
            purchasedLottos.add(new Lotto(numbers));
        }
        return List.copyOf(purchasedLottos);
    }

    public WinningLotto createWinningLotto(String winning, String bonus) {
        List<Integer> numbers = Arrays.stream(winning.split(","))
                .map(NumberUtils::parsePositiveInt)
                .toList();

        Lotto lotto = new Lotto(numbers);
        BonusNumber bonusNumber = BonusNumber.of(bonus);
        return WinningLotto.of(lotto, bonusNumber);
    }

    public LottoResults calculateResult(WinningLotto winningLotto, List<Lotto> lottos) {
        List<LottoRank> results = new ArrayList<>();
        for (Lotto target : lottos) {
            winningLotto.calculateRank(target)
                    .ifPresent(results::add);
        }
        return new LottoResults(results);
    }

    public double calculateYield(LottoResults results, String amount) {
        PurchaseAmount purchaseAmount = PurchaseAmount.of(amount);
        int purchase = purchaseAmount.getValue();
        long total = results.totalPrice();

        return (double) total / purchase * 100;
    }
}
