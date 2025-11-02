package constants;

import static constants.MessageConstants.ERROR_HEADER;

public class LottoBatchErrorMessage {
    private static final String priceIsNotRight = "%s구입금액이 %d의 배수여야 합니다.";
    public static final String PRICE_IS_NOT_RIGHT = ERROR_HEADER + String.format(priceIsNotRight,
            ERROR_HEADER, LottoSettingConstants.LOTTO_PRICE);
}
