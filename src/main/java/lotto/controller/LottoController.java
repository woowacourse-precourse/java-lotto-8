package lotto.controller;

import lotto.BonusNumber;
import lotto.Lotto;
import lotto.Payment;
import lotto.Rank;
import lotto.WinningNumbers;
import lotto.WinningTicket;
import lotto.parser.InputParser;
import lotto.service.LottoIssueService;
import lotto.service.LottoMatchService;
import lotto.service.LottoStatisticsService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoIssueService issueService;
    private final LottoMatchService matchService;
    private final LottoStatisticsService statisticsService;

    public LottoController(
            InputView inputView,
            OutputView outputView,
            LottoIssueService issueService,
            LottoMatchService matchService,
            LottoStatisticsService statisticsService
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.issueService = issueService;
        this.matchService = matchService;
        this.statisticsService = statisticsService;
    }

    public void run() {
        Payment payment = readPayment();
        List<Lotto> lottos = issueService.issueLottos(payment);
        outputView.printLottos(lottos);

        WinningTicket winningTicket = readWinningTicket();
        Map<Rank, Integer> statistics = matchService.matchAll(lottos, winningTicket);
        outputView.printStatistics(statistics);

        double profitRate = statisticsService.calculateProfitRate(payment, statistics);
        outputView.printProfitRate(profitRate);
    }

    private Payment readPayment() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                int amount = InputParser.parsePayment(input);
                return new Payment(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningTicket readWinningTicket() {
        WinningNumbers winningNumbers = readWinningNumbers();
        BonusNumber bonusNumber = readBonusNumber(winningNumbers);
        return new WinningTicket(winningNumbers, bonusNumber);
    }

    private WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                String input = inputView.readWinningNumbers();
                List<Integer> numbers = InputParser.parseWinningNumbers(input);
                return new WinningNumbers(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private BonusNumber readBonusNumber(WinningNumbers winningNumbers) {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                int number = InputParser.parseBonusNumber(input);
                BonusNumber bonusNumber = new BonusNumber(number);
                new WinningTicket(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}