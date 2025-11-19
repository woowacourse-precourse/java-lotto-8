package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

/**
 * LottoMachine
 * - 로또 발행 담당 클래스
 * - 입력된 금액에 따라 N개의 로또 생성
 */
public class LottoMachine {
    private static final int LOTTO_PRICE = 1_000;
    private static final int LOTTO_MIN_NUMBER = 1;
    private static final int LOTTO_MAX_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    /**
     * 구입 금액에 맞게 로또를 발행한다.
     */
    public List<Lotto> buyLottos(int money) {
        int count = money / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = new ArrayList<>(
                    Randoms.pickUniqueNumbersInRange(LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER, LOTTO_NUMBER_COUNT)
            );
            Collections.sort(numbers); // 정렬 후 Lotto 생성
            lottos.add(new Lotto(numbers));
        }

        return lottos;
    }
}