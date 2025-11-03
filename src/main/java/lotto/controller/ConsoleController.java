package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import lotto.Lotto;
import lotto.domain.WinningNumbers;
import lotto.io.InputParser;
import lotto.io.OutputFormatter;
import lotto.service.LotteryMachine;
import lotto.service.ResultCalculator;
import lotto.type.Rank;

public class ConsoleController {
    private final InputParser input = new InputParser();
    private final OutputFormatter output = new OutputFormatter();
    private final LotteryMachine machine = new LotteryMachine();
    private final ResultCalculator calculator = new ResultCalculator();

    public void run() {
        try {
            long budget = readBudget();
            List<Lotto> tickets = purchase(budget);
            output.printPurchased(tickets);

            WinningNumbers winning = readWinning();
            Map<Rank, Long> tally = calculator.tally(tickets, winning);
            long totalPrize = calculator.totalPrize(tally);
            String yield = calculator.yieldPercent(totalPrize, budget);
            output.printStatistics(tally, yield);
        } finally {
            Console.close();
        }
    }

    private long readBudget() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String line = Console.readLine();
                return input.parseBudget(line);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> purchase(long budget) {
        int count = (int) (budget / 1000);
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) list.add(machine.generateTicket());
        return list;
    }

    private WinningNumbers readWinning() {
        List<Integer> mains = readMainNumbers();
        int bonus = readBonusNumber();
        return new WinningNumbers(mains, bonus);
    }

    private List<Integer> readMainNumbers() {
        while (true) {
            try {
                System.out.println();
                System.out.println("당첨 번호를 입력해 주세요.");
                String line = Console.readLine();
                return input.parseMainNumbers(line);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumber() {
        while (true) {
            try {
                System.out.println();
                System.out.println("보너스 번호를 입력해 주세요.");
                String line = Console.readLine();
                return input.parseBonusNumber(line);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
