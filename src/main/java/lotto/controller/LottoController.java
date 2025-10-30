package lotto.controller;

import lotto.common.snapshot.LottoListSnapshot;
import lotto.common.snapshot.Statistics;
import lotto.model.Lotto;
import lotto.model.Money;
import lotto.model.PurchasedLottos;
import lotto.model.WinLotto;
import lotto.service.LottoService;
import lotto.util.LottoParser;
import lotto.util.MoneyParser;
import lotto.view.ExceptionView;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final ExceptionView exceptionView;
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(ExceptionView exceptionView, InputView inputView, OutputView outputView,
                           LottoService lottoService) {
        this.exceptionView = exceptionView;
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        Money money = readMoneyWithRetry();

        PurchasedLottos purchased = lottoService.createLottos(money);
        outputView.printTicketOutput(money.tickets());
        outputView.printPurchasedTicketList(new LottoListSnapshot(purchased.asList()));

        Lotto win = readWinLottoWithRetry();

        int bonus = readBonusWithRetry(win);

        WinLotto winLotto = new WinLotto(win, bonus);
        Statistics stats = lottoService.summarize(purchased, winLotto, money);
        outputView.printWinLottoOutput(stats);
    }

    private Money readMoneyWithRetry() {
        while (true) {
            try {
                String raw = inputView.readMoneyInput();
                return MoneyParser.parse(raw);
            } catch (IllegalArgumentException e) {
                exceptionView.printExceptionOutput(e.getMessage());
            }
        }
    }

    private Lotto readWinLottoWithRetry() {
        while (true) {
            try {
                String raw = inputView.readWinLottoInput();
                return new Lotto(LottoParser.parseWinningNumbers(raw)); // 검증은 Lotto가
            } catch (IllegalArgumentException e) {
                exceptionView.printExceptionOutput(e.getMessage());
            }
        }
    }

    private int readBonusWithRetry(Lotto win) {
        while (true) {
            try {
                String raw = inputView.readBonusInput();
                int bonus = LottoParser.parseBonusNumber(raw);
                new WinLotto(win, bonus);
                return bonus;
            } catch (IllegalArgumentException e) {
                exceptionView.printExceptionOutput(e.getMessage());
            }
        }
    }
}
