package lotto.model;


import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

/**
 * [기능 목록 2-1, 2-2]
 * 랜덤 로또 발행 및 여러 장 생성
 */
public class LottoFactory {

    // [기능 2-1] 랜덤 로또 한 장 생성
    public Lotto createRandomLotto() {
        List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
        return Lotto.from(numbers);
    }

    // [기능 2-2] 여러 장의 로또 생성
    public List<Lotto> createMultipleLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(createRandomLotto());
        }
        return lottos;
    }
}