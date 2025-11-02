package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.*;
import lotto.domain.Lotto;

public class LottoGenerator {

    public Lotto generateOne() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }

    public List<Lotto> generateMany(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("[ERROR] 로또 생성 개수로 음수는 허용하지 않습니다.");
        }
        List<Lotto> list = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            list.add(generateOne());
        }
        return list;
    }
}