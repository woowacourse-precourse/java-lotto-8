package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoMachine {
    public static final int LOTTO_PRICE = 1000;
    public static final int LOTTO_MAX_PRICE = 100000;

    public List<Lotto> purchaseLottos(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int numberOfLottos = purchaseAmount / LOTTO_PRICE;

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < numberOfLottos; i++) {
            lottos.add(createLotto());
        }
        return lottos;
    }

    private Lotto createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);

        return new Lotto(sortedNumbers);
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount <= 0 || purchaseAmount % LOTTO_PRICE != 0)
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        if (purchaseAmount > LOTTO_MAX_PRICE)
            throw new IllegalArgumentException("[ERROR] 1회 구매 금액은 10만 원을 초과할 수 없습니다.");
    }
}