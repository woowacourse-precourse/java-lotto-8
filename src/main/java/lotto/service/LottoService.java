package lotto.service;

import camp.nextstep.edu.missionutils.Randoms; // 라이브러리 import
import java.util.List; // import
import java.util.stream.Stream; // import
import lotto.domain.LottoConfig;
import lotto.Lotto; // import

public class LottoService {

    /**
     * 구입 금액에 따른 로또 구매 개수를 계산합니다.
     *
     * @param purchaseAmount 검증이 완료된 구입 금액
     * @return 로또 개수
     */
    public int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LottoConfig.LOTTO_PRICE;
    }

    /**
     * 구매 개수만큼 로또를 생성합니다.
     *
     * @param count 생성할 로또 개수
     * @return 생성된 Lotto 객체 리스트
     */
    public List<Lotto> generateLottos(int count) {
        return Stream.generate(this::createOneLotto)
                .limit(count)
                .toList();
    }

    // 15라인 제한 및 단일 책임 원칙을 위해 메서드 분리
    private Lotto createOneLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConfig.MIN_LOTTO_NUMBER,
                LottoConfig.MAX_LOTTO_NUMBER,
                LottoConfig.LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }
}