package lotto.service;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;

public class LottoService {
    public List<Lotto> purchases(int money) {
        // TODO: 가진 모든 돈으로 로또를 구입해서 N개의 로또를 얻는다.
    }

    public Map<Integer, Integer> getWinningResult(List<Lotto> lottos) {
        // TODO: 로또 당첨 여부 계산하여 결과 반환
    }

    public double rateOfReturn(Map<Integer, Integer> winningResult) {
        // TODO: 로또 수익률 계산
    }
}
