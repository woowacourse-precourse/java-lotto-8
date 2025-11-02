package lotto.app;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.LottoBundle;
import lotto.util.NumberValidator;

public final class LottoIssuer {

    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    private LottoIssuer() {}

    public static LottoBundle issue(int count) {
        validateCount(count);
        return createBundle(count);
    }

    private static void validateCount(int count) {
        NumberValidator.validateIssueCount(count);
    }

    private static LottoBundle createBundle(int count) {
        LottoBundle lottoBundle = new LottoBundle();

        IntStream.range(0, count)
                .mapToObj(i -> Randoms.pickUniqueNumbersInRange(
                        LOTTO_NUMBER_MIN, LOTTO_NUMBER_MAX, LOTTO_NUMBER_COUNT))
                .map(Lotto::new)
                .forEach(lottoBundle::add);

        return lottoBundle;
    }
}
