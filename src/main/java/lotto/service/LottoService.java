package lotto.service;

import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.LottoConfig;

public class LottoService {
    private List<Integer> generateLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(LottoConfig.MIN_NUMBER, LottoConfig.MAX_NUMBER, LottoConfig.SIZE);
    }
}
