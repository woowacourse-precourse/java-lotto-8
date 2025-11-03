package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.Lotto;

public class LottoGenerator {

  public static Lotto generate() {
    List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
    return new Lotto(lottoNumbers);
  }
}
