package lotto.controller;

import java.util.List;
import lotto.view.InputView;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.service.LottoService;
import lotto.domain.Lottos;
import lotto.view.OutputView;
import lotto.util.Parser;
import lotto.domain.PurchaseAmount;
import lotto.dto.StatisticsDTO;
import lotto.mapper.StatisticsMapper;
import lotto.domain.WinningNumbers;

public class LottoController {
    private final InputView inputView;
    private final Parser parser;
    private final OutputView outputView;
    private final LottoService lottoService;
    private final StatisticsMapper statisticsMapper;

    public LottoController(InputView inputView, Parser parser, OutputView outputView, LottoService lottoService,
                           StatisticsMapper statisticsMapper) {
        this.inputView = inputView;
        this.parser = parser;
        this.outputView = outputView;
        this.lottoService = lottoService;
        this.statisticsMapper = statisticsMapper;
    }

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();

        Lottos lottos = lottoService.generateLottos(purchaseAmount);
        outputView.printPurchasedLottos(lottos);

        Lotto mainNumbers = readMainNumbers();
        WinningNumbers winningNumbers = createWinningNumbers(mainNumbers);

        LottoResult result = lottoService.calculateResult(lottos, winningNumbers, purchaseAmount);
        StatisticsDTO statisticsDTO = statisticsMapper.toStatisticsDTO(result);

        outputView.printStatistics(statisticsDTO);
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
