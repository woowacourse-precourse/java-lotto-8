package constants;

import static constants.MessageConstants.ERROR_HEADER;

public class JudgeErrorMessage {
    static public final String NOT_SIX_WINNING_NUMBER= ERROR_HEADER + "당첨 번호는 6개여야 합니다.";
    static public final String JUDGING_NUMBERS_OUT_OF_RANGE = ERROR_HEADER + "당첨 번호 및 보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
    static public final String DUPLICATE_WINNING_NUMBERS = ERROR_HEADER + "당첨 번호 중 중복되는 숫자가 있으면 안 됩니다.";
}
