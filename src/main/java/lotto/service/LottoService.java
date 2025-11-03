package lotto.service;

import static lotto.constants.LottoConstant.LOTTO_NUMBER_COUNT;
import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;
import static lotto.exception.LottoErrorMessage.INVALID_UNIT_OF_MONEY;
import static lotto.exception.LottoErrorMessage.TOO_LITTLE_MONEY;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;

public class LottoService {

    public List<Lotto> purchases(int money) {
        int tickets = getTicketsForExchangeLotto(money);

        List<Lotto> lottos = new ArrayList<>();
        for (int ticket = 0; ticket < tickets; ticket++) {
            Lotto lotto = getRandomOne();
            lotto.sort();
            lottos.add(lotto);
        }
        return lottos;
    }

    private int getTicketsForExchangeLotto(int money) {
        isValidatePurchasingMoney(money);
        return money / 1000;
    }

    private void isValidatePurchasingMoney(int money) {
        if (money <= 1000) {
            throw new IllegalArgumentException(TOO_LITTLE_MONEY.getMessage());
        }
        if (money % 1000 > 0) {
            throw new IllegalArgumentException(INVALID_UNIT_OF_MONEY.getMessage());
        }
    }

    private Lotto getRandomOne() {
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(
                MINIMUM_NUMBER, MAXIMUM_NUMBER, LOTTO_NUMBER_COUNT);
        return new Lotto(new ArrayList<>(randomNumbers));
    }
}
