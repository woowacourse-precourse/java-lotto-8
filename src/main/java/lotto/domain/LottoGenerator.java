package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoGenerator {
    // 상수 없음

    // 멤버 변수
    private final NumbersPicker picker;

    // 생성자
    public LottoGenerator(NumbersPicker picker) {
        this.picker = picker;
    }

    // 메서드
    public Lotto generate() {
        List<Integer> raw = picker.pickUniqueNumbersInRange(
                Lotto.MIN_NUMBER, Lotto.MAX_NUMBER, Lotto.LOTTO_SIZE);
        List<Integer> sorted = new ArrayList<>(raw);
        Collections.sort(sorted);
        return new Lotto(sorted);
    }
}
