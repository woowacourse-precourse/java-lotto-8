package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    /**
     * 구입 금액만큼 로또를 발행합니다.
     */
    public List<Lotto> issueLottos(int purchaseAmount) {
        int lottoCount = calculateLottoCount(purchaseAmount);

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottos.add(generateLotto());
        }
        return lottos;
    }

    /**
     * 구매한 로또 개수를 반환합니다.
     */
    public int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / 1000;
    }

    /**
     * 1개의 로또를 생성합니다.
     */
    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers); // 1단계에서 만든 Lotto 클래스
    }

    // TODO: 3단계에서 당첨 계산 로직 추가
}