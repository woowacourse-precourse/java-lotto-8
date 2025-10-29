package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.service.LottoService;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final LottoService lottoService = new LottoService();

    public void run() {
        // 구입 금액 입력 및 검증
        int purchaseAmount = lottoService.inputPurchaseAmount();

        // 로또 발행
        List<Lotto> lottos = lottoService.createLottos(purchaseAmount);

        // 발행 결과 출력
        OutputView.printPurchasedLottos(lottos);

        // 당첨 번호 및 보너스 번호 입력
        List<Integer> winningNumbers = lottoService.inputWinningNumbers();
        int bonusNumber = lottoService.inputBonusNumber(winningNumbers);

        // 당첨 결과 계산
        LottoResult result = lottoService.calculateResult(lottos, winningNumbers, bonusNumber);

        // 당첨 결과 출력
        OutputView.printResult(result, purchaseAmount);

    }
}
