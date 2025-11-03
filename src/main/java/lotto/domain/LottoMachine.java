package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {

    private static final int MONEY_UNIT = 1000;

    private final NumberGenerator numberGenerator;

    public LottoMachine(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public Lottos createLottos(Money money) {
        int count = getTryCount(money);
        List<Lotto> lottos = new ArrayList<>();

        for (int tried = 0; tried < count; tried++) {
            Lotto lotto = createLotto();
            lottos.add(lotto);
        }

        return new Lottos(lottos);
    }

    private Lotto createLotto() {
        List<Integer> numbers = numberGenerator.generateNonDuplicated(LottoConstants.MIN_NUMBER,
                LottoConstants.MAX_NUMBER, LottoConstants.NUMBER_COUNT);
        return new Lotto(numbers);
    }

    private int getTryCount(Money money) {
        if (!money.canDivideWith(MONEY_UNIT)) {
            throw new IllegalArgumentException(String.format("구입 금액 단위는 %d원 입니다.", MONEY_UNIT));
        }

        if (money.lessThan(new Money(MONEY_UNIT))) {
            throw new IllegalArgumentException(String.format("구입 금액은 %d원 이상이어야 합니다.", MONEY_UNIT));
        }

        return money.won() / MONEY_UNIT;
    }
}
