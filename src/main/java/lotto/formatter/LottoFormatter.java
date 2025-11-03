package lotto.formatter;

import java.util.stream.Collectors;
import lotto.domain.Lotto;

public final class LottoFormatter {

    private LottoFormatter() {
    }

    public static String format(Lotto lotto) {
        return lotto.getNumbers().stream()
                .map(number -> String.valueOf(number.value()))
                .collect(Collectors.joining(", ", "[", "]"));
    }
}
