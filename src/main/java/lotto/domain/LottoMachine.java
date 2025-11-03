package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import lotto.constants.LottoGameConstants;

public class LottoMachine {

    private final Supplier<List<Integer>> numberGenerator;

    public LottoMachine() {
        this.numberGenerator = () -> Randoms.pickUniqueNumbersInRange(
                LottoGameConstants.LOTTO_NUMBER_MIN,
                LottoGameConstants.LOTTO_NUMBER_MAX,
                LottoGameConstants.LOTTO_NUMBER_COUNT
        );
    }

    public LottoMachine(Supplier<List<Integer>> numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public List<Lotto> purchaseLottos(int money) {
        int purchaseCount = calculatePurchaseCount(money);
        return generateLottos(purchaseCount);
    }

    private int calculatePurchaseCount(int money) {
        return money / LottoGameConstants.LOTTO_PRICE;
    }

    private List<Lotto> generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(createLotto());
        }
        return lottos;
    }

    private Lotto createLotto() {
        List<Integer> numbers = numberGenerator.get();
        return new Lotto(numbers);
    }

}