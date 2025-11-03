package lotto.controller;

import java.util.List;
import lotto.controller.dto.LottosDto;
import lotto.controller.dto.StatisticsDto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Parser parser;
    private final LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView, Parser parser, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.parser = parser;
        this.lottoService = lottoService;
    }

    public void run() {
        LottosDto lottosDto = buyLottos();

        outputView.printPurchasedLottos(lottosDto);

        StatisticsDto statisticsDto = requestWinningLottoAndCalculateStatistics();

        outputView.printStatistics(statisticsDto);
    }

    private LottosDto buyLottos() {
        while (true) {
            try {
                String rawUserInput = inputView.readPurchaseAmount();

                long purchaseAmount = parser.parsePuchaseAmount(rawUserInput);

                lottoService.saveMoney(purchaseAmount);

                return lottoService.buyLottos();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private StatisticsDto requestWinningLottoAndCalculateStatistics() {
        while (true) {
            try {
                List<Integer> winningNumbers = requestWinningNumbers();
                int bonusNumber = requestBonusNumber();

                StatisticsDto statisticsDto = lottoService.calculateStatistics(winningNumbers, bonusNumber);

                return statisticsDto;
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }

    }

    private List<Integer> requestWinningNumbers() {
        while (true) {
            try {
                String rawUserInput = inputView.readWinningNumbers();

                return parser.parseWinningNumbers(rawUserInput);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int requestBonusNumber() {
        while (true) {
            try {
                String rawUserInput = inputView.readBonusNumber();

                return parser.parseBonusNumber(rawUserInput);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
