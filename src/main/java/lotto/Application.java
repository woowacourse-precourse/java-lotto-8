package lotto;


import camp.nextstep.edu.missionutils.Console;
import java.util.List;


public class Application {
    public static void main(String[] args) {
        try {
            OutputView.print("구입금액을 입력해 주세요.");
            int amount = retrying(Input::readAmount);

            Tickets tickets = Tickets.buy(amount, new RandomLottoNumberGenerator());
            OutputView.printCount(tickets.size());
            OutputView.printTickets(tickets);

            OutputView.print("");
            OutputView.print("당첨 번호를 입력해 주세요.");
            List<Integer> wins = retrying(Input::readWinningNumbers);

            OutputView.print("");
            OutputView.print("보너스 번호를 입력해 주세요.");
            int bonus = retrying(Input::readBonusNumber);

            WinningNumbers winningNumbers = new WinningNumbers(wins, bonus);

            ResultCounter counter = ResultCounter.from(tickets, winningNumbers);

            OutputView.print("");
            OutputView.print("당첨 통계");
            OutputView.print("---");
            OutputView.printRanks(counter);
            OutputView.printProfit(counter.profitRate(amount));
        } finally {
            Console.close();
        }
    }


    private static <T> T retrying(ThrowingSupplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException | IllegalStateException e) {
                OutputView.print("[ERROR] " + e.getMessage());
            }
        }
    }

    @FunctionalInterface
    interface ThrowingSupplier<T> {
        T get();
    }
} // TODO: 프로그램 구현
