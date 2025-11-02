package lotto.domain.service;

import java.util.List;
import java.util.stream.IntStream;

import lotto.domain.model.Lotto;
import lotto.domain.model.LottoTickets;
import lotto.domain.model.LottoPurchaseAmount;
import lotto.util.ErrorMessage;
import lotto.util.LottoConstants;

public class LottoPurchaseService {

    private final LottoGenerator lottoGenerator;

    public LottoPurchaseService(LottoGenerator lottoGenerator) {
        this.lottoGenerator = lottoGenerator;
    }

    public LottoTickets purchase(LottoPurchaseAmount money) {
        validatePurchase(money);

        int ticketCount = money.divide(LottoConstants.ONE_LOTTO_PRICE);

        List<Lotto> tickets = IntStream.range(0, ticketCount)
                .mapToObj(i -> lottoGenerator.generate())
                .toList();

        return new LottoTickets(tickets);
    }

    private void validatePurchase(LottoPurchaseAmount money) {
        if (money.isLessThan(LottoConstants.ONE_LOTTO_PRICE)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_MINIMUM.getMessage());
        }
        if (money.isNotDivisibleBy(LottoConstants.ONE_LOTTO_PRICE)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_UNIT.getMessage());
        }
    }
}
