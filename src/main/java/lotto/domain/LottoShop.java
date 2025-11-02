package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class LottoShop {

    private static final int UNIT_PRICE = 1000;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private final LottoService lottoService;

    public LottoShop(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public static void validateAmount(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("1000원 단위로 구매가 가능합니다.");
        }
    }

    public static int purchaseLotto(int amount) {
        validateAmount(amount);
        return amount / UNIT_PRICE;
    }

    public void useTickets(int count) {
        lottoService.generateTickets(count, () -> Randoms.pickUniqueNumbersInRange(LOTTO_NUMBER_MIN, LOTTO_NUMBER_MAX, LOTTO_NUMBER_COUNT));
    }

}
