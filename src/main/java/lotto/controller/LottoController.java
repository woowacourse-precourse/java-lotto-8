package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;
import lotto.generator.LottoNumberGenerator;
import lotto.service.LottoService;
import lotto.service.Result;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    private final LottoService service;

    public LottoController(LottoNumberGenerator generator) {
        this.service = new lotto.service.LottoServiceImpl(generator);
    }


    public void run() {
        Money money = readMoney();
        List<Lotto> tickets = service.issueTickets(money);
        OutputView.printIssued(tickets);

        WinningNumbers winning = readWinningNumbers();
        Result result = service.judge(tickets, winning);
        double yield = service.yieldRate(result, money);
        OutputView.printStats(result, yield);
    }

    private Money readMoney() {
        while (true) {
            try {
                int amount = InputView.readPurchaseAmount();
                return new Money(amount);
            } catch (IllegalArgumentException | IllegalStateException e) {
                printError(e);
            }
        }
    }

    private WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                String mainRaw = InputView.readWinningNumbers();
                List<Integer> main = parseCsvInts(mainRaw);
                String bonusRaw = InputView.readBonusNumber();
                int bonus = Integer.parseInt(bonusRaw);
                return new WinningNumbers(main, bonus);
            } catch (IllegalArgumentException | IllegalStateException e) {
                printError(e);
            }
        }
    }

    private List<Integer> parseCsvInts(String raw) {
        String[] parts = raw.split(",");
        List<Integer> list = new ArrayList<>(parts.length);
        for (String p : parts) {
            list.add(Integer.parseInt(p.trim()));
        }
        return list;
    }

    private void printError(Exception e) {
        String msg = e.getMessage();
        if (msg != null && msg.startsWith("[ERROR]")) {
            System.out.println(msg);
            return;
        }
        System.out.println("[ERROR] " + e.getMessage());
    }
}
