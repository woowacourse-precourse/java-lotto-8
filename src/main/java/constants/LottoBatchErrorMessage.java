package constants;

public class LottoBatchErrorMessage {
    private static final String priceIsNotRight = "구입금액이 %d의 배수여야 합니다.";
    public static final String PRICE_IS_NOT_RIGHT = MessageConstants.ERROR_HEADER + String.format(priceIsNotRight,
            LottoSettingConstants.LOTTO_PRICE);
}
