package constants;

import static constants.MessageConstants.ERROR_HEADER;

public class JudgeErrorMessage {
    static public final String NOT_SIX_WINNING_NUMBER= String.format("%s 당첨 번호는 %d개여야 합니다.",
            ERROR_HEADER, LottoSettingConstants.LOTTO_NUMBER_COUNT);

    private static final String winningNumbersOutOfRangeMessage="%s 당첨 번호 및 보너스 번호는 %d부터 %d사이의 숫자여야 합니다.";
    static public final String WINNING_NUMBERS_OUT_OF_RANGE= String.format(winningNumbersOutOfRangeMessage,
            ERROR_HEADER, LottoSettingConstants.LOTTO_NUMBER_MIN, LottoSettingConstants.LOTTO_NUMBER_MAX);
    static public final String DUPLICATE_WINNING_NUMBERS=ERROR_HEADER + "당첨 번호 중 중복되는 숫자가 있으면 안 됩니다.";
}
