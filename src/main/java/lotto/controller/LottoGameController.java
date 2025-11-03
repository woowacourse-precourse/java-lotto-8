package lotto.controller;

import java.util.function.Supplier;
import lotto.Lotto;
import lotto.domain.DrawResult;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.service.IssueService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final IssueService issueService;

    public LottoGameController(InputView inputView, OutputView outputView, IssueService issueService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.issueService = issueService;
    }

    public void run() {
        PurchaseAmount amount = readPurchaseAmount();

        Lottos issuedLottos = issueLottos(amount);

        WinningNumbers winningNumbers = readWinningNumbers();
        DrawResult drawResult = issuedLottos.drawBy(winningNumbers);

        printGameResult(amount, drawResult);
    }


    private PurchaseAmount readPurchaseAmount() {
        return retry(() -> {
            outputView.requestAmount();
            String userInput = inputView.readLine();

            return PurchaseAmount.from(userInput);
        });
    }

    private Lottos issueLottos(PurchaseAmount amount) {
        Lottos issuedLottos = issueService.issueByAmount(amount);
        outputView.printIssuedLottos(issuedLottos);

        return issuedLottos;
    }

    private WinningNumbers readWinningNumbers() {
        Lotto baseNumbers = readWinningBase();

        return retry(() -> {
            outputView.printNewLine();
            outputView.requestWinningBonusNumber();
            String bonusInput = inputView.readLine();

            int bonusNumber = parseInputToBonusNumber(bonusInput);
            return WinningNumbers.of(baseNumbers, bonusNumber);
        });
    }

    private Lotto readWinningBase() {
        return retry(() -> {
            outputView.printNewLine();
            outputView.requestWinningBaseNumber();
            String baseInput = inputView.readLine();

            return Lotto.from(baseInput);
        });
    }

    private int parseInputToBonusNumber(String userInput) {
        try {
            return Integer.parseInt(userInput.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 정수만 입력할 수 있습니다.");
        }
    }

    private void printGameResult(PurchaseAmount amount, DrawResult drawResult) {
        double profitRate = drawResult.calculateProfitRateBy(amount);

        outputView.printDrawResult(drawResult);
        outputView.printProfitRate(profitRate);
    }

    private <T> T retry(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException exception) {
                outputView.printMessageWithLine(exception.getMessage());
            }
        }
    }
}
