package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import lotto.domain.LottoPolicy;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;

public class IssueService {

    public Lottos issueByAmount(PurchaseAmount amount) {
        int quantity = amount.calculateQuantity();

        return issueLottosByQuantity(quantity);
    }

    private Lottos issueLottosByQuantity(int quantity) {
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LottoPolicy.MIN_NUMBER, LottoPolicy.MAX_NUMBER,
                    LottoPolicy.LOTTO_SIZE);

            Lotto issuedLotto = new Lotto(numbers);
            lottos.add(issuedLotto);
        }

        return new Lottos(lottos);
    }
}
