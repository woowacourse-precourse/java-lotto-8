package lotto.domain;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    private static final int LOTTO_PRICE = 1000;

    public List<Lotto> issueLottos(int purchaseAmount) {
        int count = calculateLottoCount(purchaseAmount);
        List<Lotto> lottos = new ArrayList<>();
        
        for (int i = 0; i < count; i++) {
            lottos.add(createSortedLotto());
        }
        return lottos;
    }

    private int calculateLottoCount(int purchaseAmount) {
        // TODO: 8단계의 InputValidator에서 1000원 단위를 미리 검증하도록 구현
        return purchaseAmount / LOTTO_PRICE;
    }

    private Lotto createSortedLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        List<Integer> sortedNumbers = numbers.stream()
                                            .sorted()
                                            .toList();

        return new Lotto(sortedNumbers);
    }
}