package lotto.application.message;

public enum GuideMessage implements BaseMessage{

    // Lotto 입력 관련 메시지
    INPUT_PURCHASE_AMOUNT("구입 금액을 입력해주세요."),
    INPUT_WINNING_NUMBERS("당첨 번호를 입력해주세요."),
    INTPUT_BONUS_NUMBERS("보너스 번호를 입력해주세요."),

    // Lotto 도메인 관련 메시지
    PURCHASE_TICKET_AMOUNT("개를  구매했습니다");



    private final String message;

    GuideMessage(String s) {
        message = s;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
