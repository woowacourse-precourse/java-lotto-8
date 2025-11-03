package lotto;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final Parser parser;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputView inputView, Parser parser, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.parser = parser;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();

        Lottos lottos = lottoService.generateLottos(purchaseAmount);
        outputView.printPurchasedLottos(lottos);

        Lotto mainNumbers = readMainNumbers();
        WinningNumbers winningNumbers = createWinningNumbers(mainNumbers);

        LottoResult result = lottoService.calculateResult(lottos, winningNumbers, purchaseAmount);
        outputView.printStatistics(result.getRankCounts(), result.getRateOfReturn());
    }

    private PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                int amount = parser.parseAmount(input);
                return new PurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lotto readMainNumbers() {
        while (true) {
            try {
                String input = inputView.readMainNumbers();
                List<Integer> numbers = parser.parseMainNumbers(input);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private WinningNumbers createWinningNumbers(Lotto mainNumbers) {
        while (true) {
            try {
                int bonusNumber = readBonusNumber();
                return new WinningNumbers(mainNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int readBonusNumber() {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                return parser.parseBonusNumber(input);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
