package lotto;

import lotto.domain.Lotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // 객체 생성 (의존성 주입)
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoService lottoService = new LottoService();

        // 1. 로또 구입 금액 입력
        int purchaseAmount = inputView.readPurchaseAmount();

        // 2. 로또 발행
        List<Lotto> lottos = lottoService.issueLottos(purchaseAmount);
        int lottoCount = lottoService.calculateLottoCount(purchaseAmount);

        // 3. 발행된 로또 출력
        outputView.printPurchaseCount(lottoCount);
        outputView.printLottos(lottos);

        // TODO: 3단계에서 당첨 번호 입력 및 결과 출력 흐름 추가
    }
}