package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;

public class LottoService {

  public List<Lotto> buyLotto(int money) {
    // 1,000원 단위
    if (money % 1000 != 0) {
      throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
    }

    // 구매할 로또 장 수 계산
    int lottoCount = money / 1000;

    // 로또 생성
    List<Lotto> lottos = new ArrayList<>();
    for (int i = 0; i < lottoCount; i++) {
      lottos.add(LottoGenerator.generate());
    }

    return lottos;
  }
}
