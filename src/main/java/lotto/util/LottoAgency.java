package lotto.util;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.LottoBall;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoTicket;

public class LottoAgency {
    private final LottoBallGenerator generator;

    public LottoAgency(LottoBallGenerator generator) {
        this.generator = generator;
    }

    public LottoTicket createAutoTicket(LottoPurchaseAmount amount) {

        return new LottoTicket(IntStream.range(0, amount.getLottoQuantity())
                .mapToObj(i -> Lotto.ofBalls(generator.generateBalls()))
                .toList());
    }
}
