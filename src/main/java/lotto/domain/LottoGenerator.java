package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;

    public List<Lotto> generate(Integer purchaseAmount) {
        int numberOfLottos = calculateNumberOfLottos(purchaseAmount);
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < numberOfLottos; i++) {
            lottos.add(createOneLotto());
        }
        return lottos;
    }

    private Lotto createOneLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LOTTO_NUMBER_MIN, LOTTO_NUMBER_MAX, LOTTO_NUMBER_COUNT);
        return new Lotto(numbers);
    }

    private int calculateNumberOfLottos(Integer purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }
}
