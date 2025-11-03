package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    public List<Lotto> generate(int count) {
        if (count <= 0) throw new IllegalArgumentException("[ERROR] 구매 매수는 1장 이상이어야 합니다.");
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return List.copyOf(list);
    }
}
