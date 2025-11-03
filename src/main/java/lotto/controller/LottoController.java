package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Result;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.util.Parser;
import lotto.util.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final LottoService lottoService = new LottoService();

    public void run() {
        try {
            // 구입 금액 입력 및 검증
            String purchaseAmount = InputView.inputPurchaseAmount();
            Validator.validatePurchaseAmount(purchaseAmount);
            int amount = Parser.toIntStrict(purchaseAmount, "[ERROR] 구입 금액은 숫자여야 합니다.");

            // 로또 발행
            List<Lotto> lottos = lottoService.generateLottos(amount);
            OutputView.printLottos(lottos);

            // 당첨 번호 입력 및 검증
            String winningInput = InputView.inputWinningNumbers();
            Validator.validateWinningNumbers(winningInput);
            List<Integer> winningNumbers = Parser.csvToIntList(winningInput, "[ERROR] 로또 번호는 숫자여야 합니다.");

            // 보너스 번호 입력 및 검증
            String bonusInput = InputView.inputBonusNumber();
            Validator.validateBonusNumber(bonusInput, winningInput);
            int bonus = Parser.toIntStrict(bonusInput, "[ERROR] 보너스 번호는 숫자여야 합니다.");

            // 당첨 로또 생성
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonus);

            // 결과 계산
            Result result = lottoService.matchLottos(lottos, winningLotto);

            // 수익률 계산
            double profitRate = lottoService.calculateProfitRate(result, amount);

            // 결과 출력
            OutputView.printResult(result, profitRate);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run();
        } finally {
            InputView.close();
        }
    }
}
