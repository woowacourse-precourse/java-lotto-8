package data;

import constants.LottoBatchErrorMessage;
import constants.LottoSettingConstants;
import data.strategy.LottoNumberGeneratingStrategy;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoBatch {
    private LottoNumberGeneratingStrategy numberGenerator;
    private List<Lotto> batch = new ArrayList<Lotto>();

    public LottoBatch(int money) {
        this(money, new LottoNumberGeneratingStrategyImplement());
    }

    public LottoBatch(int money, LottoNumberGeneratingStrategy numberGenerator) {
        validatePrice(money);
        this.numberGenerator = numberGenerator;
        this.batch = generateBatch(money);
    }

    private List<Lotto> generateBatch(int money) {
        List<Lotto> newBatch= new ArrayList<Lotto>();
        for (int i = 0; i < money / LottoSettingConstants.LOTTO_PRICE; i++) {
            newBatch.add(new Lotto(numberGenerator.generate()));
        }

        return newBatch;
    }

    private void validatePrice(int money) {
        if (money % LottoSettingConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(LottoBatchErrorMessage.PRICE_IS_NOT_RIGHT);
        }
    }

    public List<Lotto> getBatch() {
        List<Lotto> batchBuffer = new ArrayList<>();
        for (Lotto single : this.batch) {
            batchBuffer.add(new Lotto(single.getNumbers()));
        }

        return Collections.unmodifiableList(batchBuffer);
    }

    public List<List<Integer>> getBatchAsMatrix() {
        List<List<Integer>> result = new ArrayList<>();

        for (Lotto single : this.batch) {
            List<Integer> lottoNumberBuffer = new ArrayList<>(single.getNumbers());
            result.add(lottoNumberBuffer);
        }

        return result;
    }
}
