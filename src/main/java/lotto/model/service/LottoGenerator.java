package lotto.model.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.global.ErrorMessage;
import lotto.model.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private static final int LOTTO_PRICE = 1000;

    private final int amount;

    public LottoGenerator(int price) {
        validatePrice(price);
        this.amount = calculateTicketCount(price);
    }

    public List<Lotto> generateLotto() {
        List<Lotto> lotto = new ArrayList<Lotto>();

        for (int i = 0; i < amount; i++) {
            lotto.add(convertIntegerToLotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }

        return lotto;
    }

    public int getAmount() {
        return amount;
    }

    private int calculateTicketCount(int price) {
        return price / LOTTO_PRICE;
    }

    private Lotto convertIntegerToLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    private void validatePrice(int price) {
        if (price <= 0) throw new IllegalArgumentException(ErrorMessage.of("금액은 음수 또는 0원이 될 수 없습니다."));
        if (price % LOTTO_PRICE != 0) throw new IllegalArgumentException(ErrorMessage.of("금액은 1,000원 단위로 입력해주세요."));
    }
}
