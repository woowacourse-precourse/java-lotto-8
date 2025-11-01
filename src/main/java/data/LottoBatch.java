package data;

import constants.LottoBatchErrorMessage;
import data.strategy.LottoNumberGeneratingStrategy;
import data.LottoNumberGeneratingStrategyImplement;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoBatch {
    private int price;
    private LottoNumberGeneratingStrategy numberGenerator;
    private List<Lotto> batch;

    public LottoBatch(int money) {
        this(money, new LottoNumberGeneratingStrategyImplement());
    }

    public LottoBatch(int money, LottoNumberGeneratingStrategy numberGenerator) {
        validatePrice(money);
        this.numberGenerator = numberGenerator;
    }

    private void validatePrice(int money) {
        if (money % 1000 != 0){
            throw new IllegalArgumentException(LottoBatchErrorMessage.PRICE_IS_NOT_RIGHT);
        }
    }

    public List<Lotto>getBatch() {
        return Collections.unmodifiableList(this.batch);
    }

    public List<List<Integer>> getBatchAsMatrix() {
        return new ArrayList<>();
    }
}
