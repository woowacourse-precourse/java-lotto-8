package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;
import lotto.validator.LottoValidator;

public class LottoService {

    public List<Lotto> purchases(int money) {
        int tickets = getTicketsForExchangeLotto(money);

        List<Lotto> lottos = new ArrayList<>();
        for (int ticket = 0; ticket < tickets; ticket++) {
            Lotto lotto = Lotto.ofRandomNumbers();
            lottos.add(lotto);
        }
        return lottos;
    }

    private int getTicketsForExchangeLotto(int money) {
        LottoValidator.isValidatePurchasingMoney(money);
        return money / 1000;
    }
}
