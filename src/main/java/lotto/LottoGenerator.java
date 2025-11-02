package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.Collectors;

public class LottoGenerator {

    private static final int LOTTO_START = 1;
    private static final int LOTTO_END = 45;
    private static final int LOTTO_SIZE = 6;

    // 1장의 로또번호 생성 후 6개의 번호 리스트 반환
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(LOTTO_START, LOTTO_END, LOTTO_SIZE)
                .stream()
                .sorted()
                .collect(Collectors.toList());
    }
}
