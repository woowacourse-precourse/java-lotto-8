package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.service.LottoMachine;
import lotto.service.ResultCalculator;
import lotto.support.MissionRandomGenerator;
import lotto.util.Parser;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final LottoMachine machine;
    private final ResultCalculator calculator;
    private final OutputView output;

    public LottoController() {
        this.machine = new LottoMachine(new MissionRandomGenerator());
        this.calculator = new ResultCalculator();
        this.output = new OutputView();
    }

    public void run() {
        int amount = readAmount();
        List<Lotto> lottos = machine.issue(amount);
        output.printPurchase(lottos);

        System.out.println("당첨 번호를 입력해 주세요.");
        List<Integer> winning = retryOnError(() -> Parser.parseNumbersCSV(Console.readLine().trim()));

        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        int bonus = retryOnError(() -> Parser.parseInt(Console.readLine().trim()));

        WinningNumbers wn = new WinningNumbers(winning, bonus);
        Map<Rank, Integer> tally = calculator.tally(lottos, wn);
        String profit = calculator.profitRate(tally, amount);
        output.printStatistics(tally, profit);
    }

    private int readAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return retryOnError(() -> {
            int amount = Parser.parseInt(Console.readLine());
            machine.countByAmount(amount); // 유효성만 체크 (예외 시 재입력)
            return amount;
        });
    }

    @FunctionalInterface
    private interface SupplierWithThrow<T> {
        T get();
    }

    private <T> T retryOnError(SupplierWithThrow<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
