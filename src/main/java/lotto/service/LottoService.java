package lotto.service;

import static lotto.constant.LottoPolicy.LOTTO_COUNT;
import static lotto.constant.LottoPolicy.MAX_NUMBER;
import static lotto.constant.LottoPolicy.MIN_NUMBER;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.constant.LottoPolicy;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResults;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.service.strategy.LottoNumberGenerator;
import lotto.util.NumberUtils;

public class LottoService {

    private static final int PERCENT = 100;

    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoService(LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public int ticketCount(String amount) {
        PurchaseAmount purchaseAmount = PurchaseAmount.of(amount);
        return purchaseAmount.getTicketCount();
    }

    public List<Lotto> purchaseLottos(int ticketCount) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            List<Integer> numbers = lottoNumberGenerator.generate(MIN_NUMBER, MAX_NUMBER, LOTTO_COUNT);
            tickets.add(new Lotto(numbers));
        }
        return List.copyOf(tickets);
    }

    public Lotto createLottoFrom(String winning) {
        List<Integer> numbers = Arrays.stream(winning.split(LottoPolicy.NUMBER_DELIMITER))
                .map(NumberUtils::parsePositiveInt)
                .toList();

        return new Lotto(numbers);
    }

    public BonusNumber createBonusNumberFrom(String bonus) {
        return BonusNumber.of(bonus);
    }

    public WinningLotto assembleWinningLotto(Lotto lotto, BonusNumber bonus) {
        return WinningLotto.of(lotto, bonus);
    }

    public LottoResults calculateResults(WinningLotto winningLotto, List<Lotto> lottos) {
        List<LottoRank> ranks = new ArrayList<>();
        for (Lotto target : lottos) {
            winningLotto.calculateRank(target)
                    .ifPresent(ranks::add);
        }
        return new LottoResults(ranks);
    }

    public double calculateYieldPercent(LottoResults results, int spent) {
        long totalPrize = results.totalPrice();
        return (double) totalPrize / spent * PERCENT;
    }
}
