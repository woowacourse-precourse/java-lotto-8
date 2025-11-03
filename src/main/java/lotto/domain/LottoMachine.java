package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoMachine {

    private static final int LOTTO_PRICE = 1_000;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    public Lottos issueLottos(int purchaseAmount) {
        int numberOfLottos = calculateNumberOfLottos(purchaseAmount);
        List<Lotto> issuedLottos = new ArrayList<>();

        for (int i = 0; i < numberOfLottos; i++) {
            issuedLottos.add(issueSingleLotto());
        }

        return new Lottos(issuedLottos);
    }

    private int calculateNumberOfLottos(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    private Lotto issueSingleLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN,
                LOTTO_NUMBER_MAX,
                LOTTO_NUMBER_COUNT
        );

        return createSortedLotto(numbers);
    }

    private Lotto createSortedLotto(List<Integer> numbers) {
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);

        return new Lotto(sortedNumbers);
    }
}