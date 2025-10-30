package lotto.controller;

import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoMachine;
import lotto.model.Rank;
import lotto.model.Result;
import lotto.model.WinningNumbers;
import lotto.model.generator.MissionUtilsNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public void run() {
        long amount = readAmountLoop();
        int count = (int) (amount / 1000);

        OutputView.printBought(count);

        LottoMachine machine = new LottoMachine(new MissionUtilsNumberGenerator());
        List<Lotto> tickets = machine.buy(count);
        OutputView.printTickets(tickets);

        WinningNumbers winning = readWinningLoop();
        Result result = evaluate(tickets, winning);
        double roi = result.roiPercent(amount);

        OutputView.printStats(result, roi);
    }

    private long readAmountLoop() {
        while (true) {
            try {
                String raw = InputView.readPurchaseAmount();
                return parseAmount(raw);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private long parseAmount(String raw) {
        if (raw == null) throw new IllegalArgumentException("[ERROR] 구입 금액을 입력해 주세요.");
        String trimmed = raw.trim();
        if (!trimmed.matches("\\d+")) throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자만 입력해야 합니다.");
        long amount = Long.parseLong(trimmed);
        if (amount <= 0) throw new IllegalArgumentException("[ERROR] 구입 금액은 양수여야 합니다.");
        if (amount % 1000 != 0) throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        return amount;
    }

    private WinningNumbers readWinningLoop() {
        while (true) {
            try {
                String csv = InputView.readWinningCsv();
                String bonus = InputView.readBonus();
                return WinningNumbers.of(csv, bonus);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private Result evaluate(List<Lotto> tickets, WinningNumbers winning) {
        Result result = new Result();
        for (Lotto t : tickets) {
            int m = winning.matchCount(t);
            boolean b = winning.bonusHit(t);
            Rank rank = Rank.of(m, b);
            result.add(rank);
        }
        return result;
    }
}

