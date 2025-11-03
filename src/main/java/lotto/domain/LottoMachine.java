package lotto.domain;

import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.strategy.IssueStrategy;
import lotto.exception.ErrorCode;

public class LottoMachine {

    private static final int LOTTO_UNIT_PRICE = 1_000;
    private static final int MINIMUM_AMOUNT = LOTTO_UNIT_PRICE;
    private static final int MAXIMUM_AMOUNT = 100_000;

    private final IssueStrategy issueStrategy;

    public LottoMachine(IssueStrategy issueStrategy) {
        this.issueStrategy = issueStrategy;
    }

    public Lottos purchaseLottos(int amount) {
        validate(amount);
        int count = amount / LOTTO_UNIT_PRICE;
        return issueLottos(count);
    }

    private void validate(int amount) {
        validateAmountInRange(amount);
        validateNoChange(amount);
    }

    private void validateAmountInRange(int amount) {
        if (amount < MINIMUM_AMOUNT || amount > MAXIMUM_AMOUNT) {
            throw new IllegalArgumentException(ErrorCode.INVALID_LOTTO_PURCHASE_AMOUNT.getMessage());
        }
    }

    private void validateNoChange(int amount) {
        if (amount % LOTTO_UNIT_PRICE != 0) {
            throw new IllegalArgumentException(ErrorCode.INVALID_LOTTO_PURCHASE_AMOUNT.getMessage());
        }
    }

    private Lottos issueLottos(int count) {
        List<Lotto> lottos = IntStream.range(0, count)
                .mapToObj(i -> issueStrategy.issue())
                .map(Lotto::new)
                .toList();
        return new Lottos(lottos);
    }
}
