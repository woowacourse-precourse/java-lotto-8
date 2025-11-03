package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoGenerator {

    private LottoRepository lottoRepository;

    public LottoGenerator(LottoRepository lottoRepository) {
        this.lottoRepository = lottoRepository;
    }

    public Lotto generateLottoNumbers() {
        List<Integer> nums = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
        Collections.sort(nums);
        Lotto lotto = new Lotto(nums);
        lottoRepository.addLottoList(lotto);
        return lotto;
    }
}
