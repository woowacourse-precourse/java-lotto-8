package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.PrizeInfo;
import lotto.domain.PurchaseInfo;
import lotto.domain.WinningLotto;
import lotto.service.LottoResultService;
import lotto.util.LottoGenerator;
import lotto.util.Parser;
import lotto.util.Splitter;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final Splitter splitter;
    private final Parser parser;
    private final LottoGenerator lottoGenerator;
    private final LottoResultService lottoResultService;

    public LottoController(InputView inputView, OutputView outputView, Splitter splitter, Parser parser,
                           LottoGenerator lottoGenerator, LottoResultService lottoResultService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.splitter = splitter;
        this.parser = parser;
        this.lottoGenerator = lottoGenerator;
        this.lottoResultService = lottoResultService;
    }

    public void run() {
        PurchaseInfo purchaseInfo = getValidPurchaseInfo();
        List<Lotto> purchased = buyLottos(purchaseInfo.getTicketCount());
        outputView.printPurchaseCount(purchaseInfo.getTicketCount());
        outputView.printPurchasedLottos(purchased);

        Lotto winningNumbers = getValidWinningNumbers();
        WinningLotto winningLotto = getValidWinningLotto(winningNumbers);
        Map<PrizeInfo, Long> results = lottoResultService.calculateLottoResults(purchased, winningLotto);
        outputView.printStatistics(results);

        double yield = lottoResultService.calculateYield(results, purchaseInfo.getAmount());
        outputView.printYield(yield);
    }

    private PurchaseInfo getValidPurchaseInfo() {
        while (true) {
            try {
                String rawMoney = inputView.getMoney();
                long money = parser.parseMoney(rawMoney);
                return new PurchaseInfo(money);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private List<Lotto> buyLottos(int ticketCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            lottos.add(lottoGenerator.generateLotto());
        }
        return lottos;
    }

    private Lotto getValidWinningNumbers() {
        while (true) {
            try {
                String raw = inputView.getWinningNumbers();
                List<String> rawNumbers = splitter.splitNumbers(raw);
                List<Integer> numbers = parser.parseNumbers(rawNumbers);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private WinningLotto getValidWinningLotto(Lotto winningNumbers) {
        while (true) {
            try {
                String rawNumber = inputView.getBonusNumber();
                int number = parser.parseNumber(rawNumber);
                BonusNumber bonusNumber = new BonusNumber(number);
                return WinningLotto.of(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
