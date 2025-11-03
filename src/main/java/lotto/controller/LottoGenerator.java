package lotto.controller;

import static lotto.util.Constants.LOTTO_NUMBER_COUNT;
import static lotto.util.Constants.LOTTO_PRICE;
import static lotto.util.Constants.MAX_LOTTO_NUMBER;
import static lotto.util.Constants.MIN_LOTTO_NUMBER;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.Lottos;

public final class LottoGenerator {

    private LottoGenerator() {}

    /**
     * 구입 금액만큼 로또를 생성하여 Lottos 일급 컬렉션으로 반환
     */
    public static Lottos generateLottos(int purchaseAmount) {
        int count = purchaseAmount / LOTTO_PRICE;

        List<Lotto> generatedLottos = IntStream.range(0, count)
                .mapToObj(i -> generateOneLotto())
                .collect(Collectors.toList());

        return new Lottos(generatedLottos);
    }

    private static Lotto generateOneLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                MIN_LOTTO_NUMBER,
                MAX_LOTTO_NUMBER,
                LOTTO_NUMBER_COUNT
        );

        return new Lotto(numbers);
    }
}
