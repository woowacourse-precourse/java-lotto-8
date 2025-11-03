package lotto.view;

import java.util.List;
import java.util.stream.Collectors;
import lotto.Lotto;
import lotto.domain.DrawResult;
import lotto.domain.Lottos;
import lotto.domain.WinningRules;

public class MessageFormatter {
    private static final String PRINT_ISSUED_LOTTO_COUNT_MESSAGE = "개를 구매했습니다.";
    private static final String RULE_FORMAT = "%d개 일치 (%s원) - %d개";
    private static final String RULE_FORMAT_SECOND = "%d개 일치, 보너스 볼 일치 (%s원) - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    private static final String ISSUED_LOTTO_PREFIX = "[";
    private static final String ISSUED_LOTTO_POSTFIX = "]";
    private static final String ISSUED_LOTTO_DELIMITER = ", ";

    public static List<String> lottosForm(Lottos lottos) {
        return lottos.asList().stream()
                .map(MessageFormatter::lottoForm)
                .toList();
    }

    public static String lottoForm(Lotto lotto) {
        return lotto.asList().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(ISSUED_LOTTO_DELIMITER, ISSUED_LOTTO_PREFIX, ISSUED_LOTTO_POSTFIX));
    }

    public static String issuedLottoCountForm(int lottoCount) {
        return lottoCount + PRINT_ISSUED_LOTTO_COUNT_MESSAGE;
    }

    public static List<String> drawResultForm(DrawResult result) {
        List<WinningRules> sortedRule = List.of(
                WinningRules.FIFTH,
                WinningRules.FOURTH,
                WinningRules.THIRD,
                WinningRules.SECOND,
                WinningRules.FIRST
        );

        return sortedRule.stream()
                .map(rule -> ruleLineForm(rule, result.countOf(rule)))
                .toList();
    }

    private static String ruleLineForm(WinningRules rule, int count) {
        String prize = String.format("%,d", rule.getPrize());

        if (rule == WinningRules.SECOND) {
            return String.format(RULE_FORMAT_SECOND,
                    rule.getMatchCount(), prize, count);
        }

        return String.format(RULE_FORMAT,
                rule.getMatchCount(), prize, count);
    }

    public static String profitRateForm(double profitRate) {
        double rateAsPercent = profitRate * 100.0;
        return String.format(PROFIT_RATE_FORMAT, rateAsPercent);
    }

}

