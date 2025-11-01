package constants;

import static constants.MessageConstants.ERROR_HEADER;

public class LottoErrorMessage {
    static public final String NOT_SIX_NUMBERS= ERROR_HEADER + "로또 번호는 6개여야 합니다.";
    static public final String NUMBER_OUT_OF_RANGE= ERROR_HEADER + "로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    static public final String DUPLICATE_NUMBERS= ERROR_HEADER + "로또 번호 중 중복되는 숫자가 있으면 안 됩니다.";
}
