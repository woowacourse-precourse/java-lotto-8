package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.model.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    // 요청한 개수만큼 로또를 생성
    public List<Lotto> generate(int count) {
        List<Lotto> lottos = new ArrayList<>();
        
        for (int i = 0; i < count; i++) {
            lottos.add(generateSingleLotto());
        }
        
        return lottos;
    }

    // 단일 로또 생성
    private Lotto generateSingleLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
        return new Lotto(numbers);
    }
}