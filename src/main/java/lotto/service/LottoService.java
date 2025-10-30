package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;

public class LottoService {

    private final int LOTTO_NUMBER_COUNT = 6;

    public List<Lotto> purchases(int money) {
        int tickets = getTickets(money);

        List<Lotto> lottoTickets = new ArrayList<>();

        for (int ticket = 0; ticket < tickets; ticket++) {
            Lotto lotto = getRandomOne();
            lottoTickets.add(lotto);
        }
        return lottoTickets;
    }

    public Map<Integer, Integer> getWinningResult(List<Lotto> lottos) {
        // TODO: 로또 당첨 여부 계산하여 결과 반환
    }

    public double rateOfReturn(Map<Integer, Integer> winningResult) {
        // TODO: 로또 수익률 계산
    }

    private int getTickets(int money) {
        isValidatePurchasingMoney(money);
        return money / 1000;
    }

    private void isValidatePurchasingMoney(int money) {
        if (money <= 1000) {
            throw new IllegalArgumentException("금액은 1000원 이상이어야 합니다.");
        }
        if (money % 1000 > 0) {
            throw new IllegalArgumentException("금액은 1000원 단위여야 합니다.");
        }
    }

    private Lotto getRandomOne() {
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, LOTTO_NUMBER_COUNT);
        return new Lotto(randomNumbers);
    }
}
