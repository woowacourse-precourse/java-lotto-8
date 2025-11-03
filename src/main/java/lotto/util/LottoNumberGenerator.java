package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import java.util.ArrayList;
import java.util.List;

public class LottoNumberGenerator {

    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    // 여러 장의 로또 생성
    public static List<Lotto> generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) { // Indent 1
            lottos.add(generateSingleLotto()); // Indent 2
        }
        return lottos;
    }

    // 단일 로또 생성
    private static Lotto generateSingleLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN,
                LOTTO_NUMBER_MAX,
                LOTTO_NUMBER_COUNT
        );
        // Lotto 생성자가 6개, 범위, 중복 검사
        return new Lotto(numbers);
    }
}