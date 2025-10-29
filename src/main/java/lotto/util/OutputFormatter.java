package lotto.util;

import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;

public class OutputFormatter {

    private final String ERROR_MESSAGE = "[ERROR] ";
    private final String PURCHASE_LOTTO_NUMBER = "%s개를 구매했습니다.";
    private final String LEFT_SQUARE_BRACKETS = "[";
    private final String RIGHT_SQUARE_BRACKETS = "]";

    public String formatPurchaseLottoCount(int count) {
        return String.format(PURCHASE_LOTTO_NUMBER, count);
    }

    public String formatGeneratedLotto(Lotto lotto) {
        String numbers = lotto.getLotto().stream()
                              .map(String::valueOf)
                              .collect(Collectors.joining(", "));

        return LEFT_SQUARE_BRACKETS + numbers + RIGHT_SQUARE_BRACKETS;
    }

    public String formatResult(LottoResult lottoResult) {
        return null;
    }

    public String formatError(String message) {
        return ERROR_MESSAGE + message;
    }
}
