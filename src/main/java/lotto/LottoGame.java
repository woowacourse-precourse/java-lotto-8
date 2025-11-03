package lotto;

import lotto.Dto.LottoResult;
import lotto.Dto.LottoTickets;
import lotto.Framework.ApplicationRunner;
import lotto.Framework.Autowired;
import lotto.Framework.Component;
import lotto.Input.InputView;
import lotto.LottoService.LottoService;
import lotto.Output.OutputView;
import lotto.Validator.Validator;

@Component
public class LottoGame implements ApplicationRunner {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;
    private final Validator validator;

    @Autowired
    public LottoGame(InputView inputView, OutputView outputView, LottoService lottoService, Validator validator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
        this.validator = validator;
    }

    @Override
    public void run(String... args) {
        try {
            int price = getValidPurchaseAmount();
            int[] winningNumbers = getValidwinningNumbers();
            int bonusNumber = getValidBonusNumber(winningNumbers);

            LottoTickets myTickets = lottoService.purchaseLottos(price);
            outputView.printPurchasedLottos(myTickets);

            LottoResult result = lottoService.calculateResult(
                    myTickets, winningNumbers, bonusNumber
            );
            outputView.outputWinningHistory(result);

        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
        }
    }

    private int getValidPurchaseAmount() {
        while(true) {
            try {
                String purchaseAmountStr = inputView.purchaseAmountInput();
                return validator.inputPurchaseAmount(purchaseAmountStr);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }

        }
    }

    private int[] getValidwinningNumbers() {
        while(true) {
            try {
                String winningNumbers = inputView.winningNumbersInput();
                return validator.inputNumberList(winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int getValidBonusNumber(int[] winningNumbers) {
        while(true) {
            try {
                String bonusNumber = inputView.bonusNumberInput();
                return validator.inputBonusNumber(bonusNumber, winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
