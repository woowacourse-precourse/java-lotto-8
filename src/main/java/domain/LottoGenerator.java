package domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.IntStream;

/**
 * 로또 번호 생성기 클래스
 */
public final class LottoGenerator {

    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int COUNT = 6;

    private Lotto getLotto() {
        return new Lotto(generateLotto());
    }

    /**
     * count만큼 로또 번호를 생성하여 Lottos로 반환
     *
     * @param count
     * @return
     */
    public Lottos getLottos(int count) {
        return new Lottos(generateLottos(count));
    }

    private List<Integer> generateLotto() {
        return Randoms.pickUniqueNumbersInRange(MIN, MAX, COUNT);
    }

    private List<Lotto> generateLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> getLotto())
                .toList();
    }
}
