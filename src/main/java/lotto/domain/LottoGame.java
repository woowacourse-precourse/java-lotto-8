package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LottoGame {

    private final long purchaseAmount;
    private static final int PRICE = 1000;

    public LottoGame(long purchaseAmount) {
        validate(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    private void validate(long purchaseAmount) {
        if (purchaseAmount < PRICE || purchaseAmount % PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public int count() {
        return (int) (purchaseAmount / PRICE);
    }

    public Lottos publishAutoLottos() {
        List<Lotto> lottoList = IntStream.range(0, count())
                .mapToObj(i -> new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)))
                .collect(Collectors.toList());

        return new Lottos(lottoList);
    }

    public long purchaseAmount() {
        return purchaseAmount;
    }
}
