package lotto;

import lotto.Lotto;
import lotto.LottoGenerator;
import lotto.LottoView; // 추가

import java.util.List;

public class LottoController {

    // ... (기존 필드: lottoValidator)
    private final LottoGenerator lottoGenerator = new LottoGenerator(); // 추가
    private final LottoView lottoView = new LottoView(); // 추가

    public void run() {
        int lottoCount = getPurchaseAmount(); // 1단계 기능 호출

        List<Lotto> purchasedLottos = buyLottos(lottoCount); // 새로 추가

        lottoView.printLottoCount(lottoCount); // 3단계 기능 호출
        lottoView.printLottos(purchasedLottos); // 3단계 기능 호출

        // ... (다음 단계)
    }

    // (1) 구입 금액 입력 및 검증 (기존 메서드)
    // ... getPurchaseAmount() 메서드 유지 ...

    // (2) 로또 발행 및 저장 기능 (새로 추가)
    private List<Lotto> buyLottos(int count) {
        return lottoGenerator.generateLottos(count);
    }
}