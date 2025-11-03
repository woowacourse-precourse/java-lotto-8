package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResult;
import lotto.domain.ProfitCalculator;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.infrastructure.RandomNumbersPicker;
import lotto.parser.InputParser;
import lotto.util.Messages;

public class Application {
    // 상수
    private static final long UNIT_PRICE = 1000L;

    // 멤버 변수 없음

    // 생성자 없음

    // 메서드
    public static void main(String[] args) {
        try {
            run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e; // 최상단에서 재전파 (예기치 못한 오류 상황)
        }
    }

    private static void run() {
        long amount = readAmountWithRetry();
        int count = (int) (amount / UNIT_PRICE);

        List<Lotto> tickets = generateTickets(count);
        printPurchased(tickets);

        WinningNumbers winning = readWinningWithRetry();
        LottoResult result = evaluate(tickets, winning);

        printStatistics(result, amount);
    }

    private static long readAmountWithRetry() {
        System.out.println(Messages.PROMPT_AMOUNT);
        while (true) {
            try {
                String line = Console.readLine();
                return InputParser.parseAmount(line);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static WinningNumbers readWinningWithRetry() {
        System.out.println();
        System.out.println(Messages.PROMPT_WINNING);
        List<Integer> winning;
        while (true) {
            try {
                winning = InputParser.parseWinningNumbers(Console.readLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println();
        System.out.println(Messages.PROMPT_BONUS);
        int bonus;
        while (true) {
            try {
                bonus = InputParser.parseBonusNumber(Console.readLine());
                return new WinningNumbers(winning, bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Lotto> generateTickets(int count) {
        LottoGenerator generator = new LottoGenerator(new RandomNumbersPicker());
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(generator.generate());
        }
        return tickets;
    }

    private static void printPurchased(List<Lotto> tickets) {
        System.out.println(tickets.size() + Messages.MSG_PURCHASED_COUNT_SUFFIX);
        for (Lotto t : tickets) {
            System.out.println(t);
        }
    }

    private static LottoResult evaluate(List<Lotto> tickets, WinningNumbers winning) {
        LottoResult result = new LottoResult();
        result.collect(tickets, winning);
        return result;
    }

    private static void printStatistics(LottoResult result, long amount) {
        System.out.println();
        System.out.println(Messages.TITLE_STAT);
        System.out.println(Messages.TITLE_SEPARATOR);

        for (Rank r : Rank.printableOrder()) {
            System.out.println(formatRankLine(r, result.countOf(r)));
        }

        String rate = ProfitCalculator.rateAsPercent(result.totalPrize(), amount);
        System.out.println(Messages.MSG_TOTAL_PROFIT_PREFIX + rate + Messages.MSG_TOTAL_PROFIT_SUFFIX);
    }

    private static String formatRankLine(Rank rank, int count) {
        // Rank.label()은 요구 포맷 문자열을 내장하고 있음
        return rank.label() + " - " + count + "개";
    }
}
