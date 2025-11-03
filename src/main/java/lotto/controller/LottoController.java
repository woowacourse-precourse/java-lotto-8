package lotto.controller;

import lotto.model.LottoResult;
import lotto.model.LottoTickets;
import lotto.model.Money;
import lotto.model.WinningLotto;
import lotto.service.LottoServiceImpl;
import lotto.validation.ValidationFacade;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoServiceImpl lottoServiceImpl;
    private final ValidationFacade validationFacade;

    public LottoController(
            InputView inputView,
            OutputView outputView,
            LottoServiceImpl lottoServiceImpl,
            ValidationFacade validationFacade
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoServiceImpl = lottoServiceImpl;
        this.validationFacade = validationFacade;
    }

    public void run() {
        // 1) 금액 단계: 금액만 재입력
        Money money = promptPurchaseAmount();

        // 2) 티켓 발행/출력
        LottoTickets tickets = lottoServiceImpl.purchaseTickets(money);
        outputView.printLottoTickets(tickets);

        // 3) 당첨번호 단계: 당첨번호만 재입력
        List<Integer> winningNumbers = promptWinningNumbers();

        // 4) 보너스번호 단계: 보너스만 재입력 (WinningLotto 생성 시 최종 중복/범위 검증)
        WinningLotto winningLotto = promptWinningLotto(winningNumbers);

        // 5) 결과 계산/출력
        LottoResult result = lottoServiceImpl.evaluate(tickets, winningLotto);
        double profitRate = lottoServiceImpl.calculateProfitRate(result, money);
        outputView.printStatistics(result, profitRate);
    }

    private Money promptPurchaseAmount() {
        while (true) {
            try {
                String raw = inputView.inputPurchaseAmount();
                return validationFacade.parseAndValidatePurchaseAmount(raw);
            } catch (IllegalArgumentException | IllegalStateException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Integer> promptWinningNumbers() {
        while (true) {
            try {
                String raw = inputView.inputWinningNumbers();
                return validationFacade.parseAndValidateLottoNumbers(raw);
            } catch (IllegalArgumentException | IllegalStateException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private WinningLotto promptWinningLotto(List<Integer> winningNumbers) {
        while (true) {
            try {
                String raw = inputView.inputBonusNumber();
                int bonus = validationFacade.parseAndValidateBonusNumber(raw);
                return new WinningLotto(winningNumbers, bonus);
            } catch (IllegalArgumentException | IllegalStateException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
