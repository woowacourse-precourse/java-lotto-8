package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LottoIssuer {
    public static final int LOTTO_PRICE = 1000;

    public List<Lotto> issueLottos(long purchaseAmount) {
        int numberOfLottos = calculateLottoCount(purchaseAmount);

        return IntStream.range(0, numberOfLottos)
                .mapToObj(i -> generateLotto())
                .collect(Collectors.toList());
    }

    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                Lotto.MIN_LOTTO_NUMBER,
                Lotto.MAX_LOTTO_NUMBER,
                Lotto.LOTTO_NUMBER_SIZE
        );
        return new Lotto(numbers); // Lotto 생성자가 정렬 및 검증
    }

    private int calculateLottoCount(long purchaseAmount) {
        // 검증은 InputView 단계에서 완료되었다고 가정
        return (int) (purchaseAmount / LOTTO_PRICE);
    }
}
