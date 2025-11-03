package lotto.application.message;

public enum GuideMessage implements BaseMessage{

    // Lotto 입력 관련 메시
    INPUT_PURCHASE_AMOUNT("구입 금액을 입력해주세요.");







    private final String message;

    GuideMessage(String s) {
        message = s;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
