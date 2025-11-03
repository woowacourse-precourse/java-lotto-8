package lotto.controller;

import lotto.exception.Validator;
import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.service.LottoService;
import lotto.view.Input;
import lotto.view.Output;

import java.util.List;

public class LottoController {
    Input input = new Input();
    Output output = new Output();
    Validator validator = new Validator();
    LottoService service = new LottoService();

    public void run() {
        // 구매 금액 입력 및 검증
        String lottoPrice;

        while (true) {
            lottoPrice = input.readLottoPrice();
            try {
                validator.validatePurchasePrice(lottoPrice);
                break;
            } catch (IllegalArgumentException e) {
                output.printErrorMessage(e.getMessage());
            }
        }

        // 구매 수량 출력
        int purchaseCount = Integer.parseInt(lottoPrice) / 1000;
        output.printPurchaseCount(purchaseCount);

        // 로또 번호 생성 및 출력
        List<Lotto> lottos = service.generateLotto(purchaseCount);
        output.printLottos(lottos);

        // 당첨 번호 입력 및 검증
        String winningNumbers;
        int[] winningNumbersArray;
        while (true) {
            winningNumbers = input.readWinningNumbers();
            try {
                winningNumbersArray = validator.validateWinningNumbers(winningNumbers);
                break;
            } catch (IllegalArgumentException e) {
                output.printErrorMessage(e.getMessage());
            }
        }

        // 보너스 번호 입력 및 검증
        String bonusNumber;
        while (true) {
            bonusNumber = input.readBonusNumber();
            try {
                validator.validateBonusNumber(bonusNumber, winningNumbersArray);
                break;
            } catch (IllegalArgumentException e) {
                output.printErrorMessage(e.getMessage());
            }
        }

        int bonus = Integer.parseInt(bonusNumber);

        // 당첨 결과 계산
        LottoResult result = service.calculateResult(lottos, winningNumbersArray, bonus);

        // 당첨 결과 출력
        output.printLottoResult(result);
        output.printYield(result.yieldPercent());
    }
}
