package lotto.message;

public enum OutputMessage {

    PURCHASE_OUTPUT_MESSAGE("개를 구매했습니다."),
    RESULT_HEAD_OUTPUT_MESSAGE("당첨 통계\n---\n");

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
