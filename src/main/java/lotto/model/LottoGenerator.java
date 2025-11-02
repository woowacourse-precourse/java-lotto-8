package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.LongStream;


public class LottoGenerator {
    private final int PRICE_PER_LOTTO = 1000;
    private final int START_INCLUSIVE = 1;
    private final int END_INCLUSIVE = 45;
    private final int COUNT = 6;

    private final long purchase;

    public LottoGenerator(Long purchase) {
        this.purchase = purchase;
    }

    public List<Lotto> generate() {
        return LongStream.range(0, purchase / PRICE_PER_LOTTO)
                .mapToObj(i -> generateRandomLottoNumber())
                .toList();
    }

    private Lotto generateRandomLottoNumber() {
        List<Integer> randoms = Randoms.pickUniqueNumbersInRange(START_INCLUSIVE, END_INCLUSIVE, COUNT);
        return new Lotto(randoms);
    }
}
