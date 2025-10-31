package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;

public class IssueService {
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    public Lottos issueByAmount(PurchaseAmount amount) {
        int quantity = amount.calculateQuantity();

        return issueLottosByQuantity(quantity);
    }

    private Lottos issueLottosByQuantity(int quantity) {
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, 6);

            Lotto issuedLotto = new Lotto(numbers);
            lottos.add(issuedLotto);
        }

        return new Lottos(lottos);
    }
}
