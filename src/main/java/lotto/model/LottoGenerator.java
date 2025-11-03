package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.LongStream;
import lotto.util.Constants;


public class LottoGenerator {
    private final long purchase;

    public LottoGenerator(Long purchase) {
        this.purchase = purchase;
    }

    public List<Lotto> generate() {
        return LongStream.range(0, purchase / Constants.PRICE_PER_LOTTO)
                .mapToObj(i -> generateRandomLottoNumber())
                .toList();
    }

    private Lotto generateRandomLottoNumber() {
        List<Integer> randoms = Randoms.pickUniqueNumbersInRange(Constants.START_INCLUSIVE, Constants.END_INCLUSIVE,
                Constants.LOTTO_COUNT);
        return new Lotto(randoms);
    }
}
