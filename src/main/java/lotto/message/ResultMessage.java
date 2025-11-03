package lotto.message;

public enum ResultMessage {
    SAME_3_RESULT_MESSAGE("3개 일치 (5,000원) - %d개"),
    SAME_4_RESULT_MESSAGE("4개 일치 (50,000원) - %d개"),
    SAME_5_RESULT_MESSAGE("5개 일치 (1,500,000원) - %d개"),
    SAME_5_BONUS_RESULT_MESSAGE("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개"),
    SAME_6_RESULT_MESSAGE("6개 일치 (2,000,000,000원) - %d개"),
    MARGIN_RESULT_MESSAGE("총 수익률은 %.1f%%입니다.");

    private final String message;

    ResultMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getMessage(int count) {
        return String.format(message, count) + "\n";
    }

    public String getMessage(double margin) {
        return String.format(message, margin);
    }
}
