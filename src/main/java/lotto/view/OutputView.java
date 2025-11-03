package lotto.view;

import lotto.constants.ViewMessages;
import lotto.domain.model.Lotto;
import lotto.domain.model.Tickets;
import lotto.domain.model.result.Results;
import lotto.domain.rule.Rank;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;

import static lotto.constants.ViewMessages.*;

public class OutputView {

    private OutputView() {}

    public static void printError(String message) {
        System.out.println(ERROR_PREFIX + (message == null ? "" : message));
    }

    public static void promptPurchaseAmount() {
        System.out.println(PROMPT_PURCHASE);
    }
    public static void promptWinningNumbers() {
        System.out.println(PROMPT_WINNING);
    }

    public static void promptBonusNumber() {
        System.out.println(PROMPT_BONUS);
    }

    public static void printPurchased(Tickets tickets) {
        System.out.printf(PURCHASED_COUNT_FMT, tickets.getTicketsSize());
        for (Lotto l : tickets.asList()) {
            System.out.println(l.getNumbers());
        }
    }

    public static void printResults(Results results) {
        System.out.println(RESULT_TITLE);
        System.out.println(RESULT_DIVIDER);

        Arrays.stream(Rank.values())
                .filter(r -> !r.isMiss())
                .sorted(Comparator.comparingInt(Rank::getMatchCount))
                .forEach(r ->
                        System.out.printf(RANK_LINE_FMT,
                                RankLineFormatter.lineOf(r),
                                results.countOf(r))
                );
        BigDecimal percent = results.profitRatePercent();
        System.out.printf(PROFIT_FMT, percent.toPlainString());
    }


}
