package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.constants.LottoConstants;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class LottoMachine {

    // 구매 금액만큼 로또 발행
    public List<Lotto> purchaseLottos(int money) {
        int count = calculateLottoCount(money);
        return IntStream.range(0, count)
                .mapToObj(i -> createLotto())
                .toList();
    }

    // 발행 갯수 계산
    private int calculateLottoCount(int money) {
        return money / LottoConstants.LOTTO_PRICE;
    }

    // 로또 번호 생성
    private Lotto createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.LOTTO_NUMBER_MIN,
                LottoConstants.LOTTO_NUMBER_MAX,
                LottoConstants.LOTTO_NUMBER_COUNT
        );
        return new Lotto(new ArrayList<>(numbers));
    }
}
