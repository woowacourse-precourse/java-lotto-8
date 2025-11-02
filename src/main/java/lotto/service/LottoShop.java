package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.List;

public class LottoShop {

    private static final int UNIT_PRICE = 1000;
    private final LottoService lottoService;

    public LottoShop(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public static void validateAmount(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("금액의 단위가 일치하지 않습니다.");
        }
    }

    public static int purchaseLotto(int amount) {
        validateAmount(amount);
        return amount / UNIT_PRICE;
    }

    public void useTickets(int count) {
        lottoService.generateTickets(count, () -> Randoms.pickUniqueNumbersInRange(1,45,6));
    }

    public Lotto generateLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

}
