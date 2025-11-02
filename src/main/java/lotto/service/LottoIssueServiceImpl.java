package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.Payment;

import java.util.ArrayList;
import java.util.List;

public class LottoIssueServiceImpl implements LottoIssueService {
    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    @Override
    public int calculateLottoCount(Payment payment) {
        return payment.getAmount() / LOTTO_PRICE;
    }

    @Override
    public List<Lotto> issueLottos(Payment payment) {
        int count = calculateLottoCount(payment);
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(generateLotto());
        }
        return lottos;
    }

    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN,
                LOTTO_NUMBER_MAX,
                LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }
}