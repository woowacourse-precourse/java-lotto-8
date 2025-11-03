package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.global.constant.LottoConstant;

public class LottoGenerator {
    private final Money money;

    public LottoGenerator(Money money) {
        this.money = money;
    }

    public List<Lotto> generateRandomLottos() {
        int quantity = money.getQuantity();

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            lottos.add(generateRandomLotto());
        }
        return lottos;
    }

    private Lotto generateRandomLotto() {
        return new Lotto(
                Randoms.pickUniqueNumbersInRange(
                        LottoConstant.MIN_LOTTO_NUMBER,
                        LottoConstant.MAX_LOTTO_NUMBER,
                        LottoConstant.LOTTO_NUMBER_SIZE
                ));
    }
}
