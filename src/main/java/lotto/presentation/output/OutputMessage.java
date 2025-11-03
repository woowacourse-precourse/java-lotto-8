package lotto.presentation.output;

import java.util.MissingFormatArgumentException;

public enum OutputMessage {
    NUMBER_OF_LOTTO_VIEW_MESSAGE("%d개를 구매했습니다."),
    RATE_OF_RETURN_VIEW_MESSAGE("총 수익률은 %s%%입니다."),
    LOTTO_STATISTIC_VIEW_MESSAGE("당첨 통계\n---\n%s");

    private final String format;

    OutputMessage(String format) {
        this.format = format;
    }

    public String format(Object... args) {
        try {
            return String.format(format, args);
        } catch (MissingFormatArgumentException e) {
            String errorMessage = String.format("메시지 템플릿의 인자 개수가 부족합니다. (템플릿: %s)", this.format);
            throw new IllegalArgumentException(errorMessage, e);
        }
    }
}
