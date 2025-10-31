package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Collections;
import java.util.List;

public class LottoGenerator {

    private LottoRepository lottoRepository = new LottoRepository();
    private Lotto lotto;
    private List<Integer> numbers;

    public LottoGenerator() {
    }

    public void generateLottoNumbers() {
        this.numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        Collections.sort(numbers);
        lotto = new Lotto(numbers);
        lottoRepository.addLottoList(lotto);
    }
}
