package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.constants.LottoConstants;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LottoGenerator {
    private LottoGenerator() {
    }

    public static List<Lotto> generateLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> generateSingleLotto())
                .collect(Collectors.toList());
    }

    private static Lotto generateSingleLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.MIN_NUMBER,
                LottoConstants.MAX_NUMBER,
                LottoConstants.NUMBER_COUNT
        );
        return new Lotto(numbers);
    }
}

