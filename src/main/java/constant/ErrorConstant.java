package constant;

public class ErrorConstant {
    public static final String HEADER = "[ERROR] ";
    public static final String INVALID_PURCHASE_AMOUNT = "양수 값을 입력해주세요.";
    public static final String INVALID_ANSWER_NUMBER = "서로 다른 양수값 "
            + NumberConstant.LOTTO_NUMBER_LENGTH
            + "개를 입력해주세요. ("
            + NumberConstant.LOTTO_NUMBER_MIN + "~" + NumberConstant.LOTTO_NUMBER_MAX + ")";
    public static final String INVALID_BONUS_NUMBER = "보너스 번호가 양수값이 아니거나, 당첨 번호와 중복됩니다.";
}
