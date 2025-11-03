package lotto.ui;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import lotto.dto.LottoInfo;
import lotto.dto.LottoResultInfo;

public class OutputView {
    public static final String PURCHASE_CASH_PROMPT = "구입금액을 입력해 주세요.";
    public static final String PURCHASE_CASH_SHOW = "\n%d개를 구매했습니다.";
    public static final String WINNING_NUM_PROMPT = "당첨 번호를 입력해 주세요.";
    public static final String BONUS_NUM_PROMPT = "\n보너스 번호를 입력해 주세요.";
    public static final String LOTTO_RESULT_PROMPT = "\n당첨 통계";
    public static final String DIVIDER = "---";

    private static final String LOTTO_PREFIX = "[";
    private static final String LOTTO_SUFFIX = "]";
    private static final String LOTTO_DELIMITER = ", ";

    private static final String MATCH_COUNT_SUFFIX = "개 일치";
    private static final String BONUS_BALL_PHRASE = ", 보너스 볼 일치";
    private static final String WON_SUFFIX = "원";

    private static final String RESULT_FORMAT = "%s (%s) - %d개";
    private static final String PRIZE_FORMAT = "%,d%s";

    private static final String TOTAL_RETURN_FORMAT = "총 수익률은 %.1f%%입니다.%n";

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printGeneratedLotto(List<LottoInfo> generatedLottoInfos) {
        System.out.printf(PURCHASE_CASH_SHOW + "%n", generatedLottoInfos.size());
        generatedLottoInfos.stream()
                .map(this::makeUserLottoView)
                .forEach(System.out::println);
        System.out.println();
    }

    public void printRankMatchResult(List<LottoResultInfo> lottoResults) {
        System.out.println(LOTTO_RESULT_PROMPT);
        System.out.println(DIVIDER);

        lottoResults.stream()
                .map(this::makeLottoResultView)
                .forEach(System.out::println);

        System.out.println();
    }

    public void printLottReturns(BigDecimal lottoReturn) {
        System.out.printf(TOTAL_RETURN_FORMAT, lottoReturn);
    }

    private String makeUserLottoView(LottoInfo lottoInfo) {
        return lottoInfo.lottoNumbers().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(LOTTO_DELIMITER, LOTTO_PREFIX, LOTTO_SUFFIX));
    }

    private String makeLottoResultView(LottoResultInfo info) {
        String matchPhrase = makeMatchPhrase(info.matchCount(), info.requiredBonus());
        String formattedPrize = formatPrize(info.prize());
        return String.format(RESULT_FORMAT, matchPhrase, formattedPrize, info.rankCount());
    }

    private String makeMatchPhrase(int requiredCount, boolean requireBonus) {
        StringBuilder phrase = new StringBuilder()
                .append(requiredCount)
                .append(MATCH_COUNT_SUFFIX);

        if (requireBonus) {
            phrase.append(BONUS_BALL_PHRASE);
        }
        return phrase.toString();
    }

    private String formatPrize(int prize) {
        return String.format(PRIZE_FORMAT, prize, WON_SUFFIX);
    }
}
