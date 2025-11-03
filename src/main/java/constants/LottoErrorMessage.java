package constants;

import static constants.MessageConstants.ERROR_HEADER;

public class LottoErrorMessage {
    static public final String NOT_LOTTO_NUMBER_COUNT = String.format("%s로또 번호는 %d개여야 합니다.",
            ERROR_HEADER, LottoSettingConstants.LOTTO_NUMBER_COUNT);
    static public final String NUMBER_OUT_OF_RANGE = String.format("%s로또 번호는 %d부터 %d 사이의 숫자여야 합니다.",
            ERROR_HEADER, LottoSettingConstants.LOTTO_NUMBER_MIN, LottoSettingConstants.LOTTO_NUMBER_MAX);
    static public final String DUPLICATE_NUMBERS = String.format("%s로또 번호 중 중복되는 숫자가 있으면 안 됩니다.",
            ERROR_HEADER);
}