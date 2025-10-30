package domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class LottoTicketing {
    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int SIZE = 6;

    private LottoTicketing(){
    }

    public static Lotto issueOne() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN, MAX, SIZE);
        return new Lotto(numbers);
    }

    public static List<Lotto> issueMany(int count) {
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> issueOne())
                .toList();
    }
}
