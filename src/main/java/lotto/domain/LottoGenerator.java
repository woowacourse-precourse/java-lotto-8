package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    public Lottos generate(int amount) {
        validateAmount(amount);

        int ticketCount = amount / LOTTO_PRICE;
        List<Lotto> lottoList = new ArrayList<>();

        for (int i=0; i<ticketCount; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
            Lotto lotto = new Lotto(numbers);
            lottoList.add(lotto);
        }

        return new Lottos(lottoList);
    }

    private void validateAmount(int amount) {
        if (amount < LOTTO_PRICE || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_PURCHASE_AMOUNT_UNIT);
        }
    }

}
