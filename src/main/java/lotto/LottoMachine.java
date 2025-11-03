package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 로또를 발행하는 클래스
 */
public class LottoMachine {

    /**
     * 구입 금액에 해당하는 개수만큼 로또를 발행한다.
     *
     * @param amount 구입 금액
     * @return 발행된 로또 리스트
     */
    public List<Lotto> purchaseLottos(int amount) {
        int count = amount / LottoConstants.LOTTO_PRICE;
        return generateLottos(count);
    }

    private List<Lotto> generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(generateLotto());
        }
        return lottos;
    }

    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.MIN_NUMBER,
                LottoConstants.MAX_NUMBER,
                LottoConstants.LOTTO_NUMBER_COUNT
        );
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        return new Lotto(sortedNumbers);
    }
}
