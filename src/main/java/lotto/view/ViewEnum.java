package lotto.view;

public enum ViewEnum {
    INPUT_MONEY_MSG("구입금액을 입력해 주세요."),
    INPUT_NUMBER_MSG("당첨 번호를 입력해 주세요."),
    INPUT_BONUS_NUMBER_MSG("보너스 번호를 입력해 주세요."),

    OUTPUT_COUNT_MSG("%d개를 구매했습니다."),
    OUTPUT_FINAL_MSG("당첨 통계\n---"),
    OUTPUT_FORTH_MSG("3개 일치 (5,000원) - %d개"),
    OUTPUT_THIRD_MSG("4개 일치 (50,000원) - %d개"),
    OUTPUT_SECOND_MSG("5개 일치 (1,500,000원) - %d개"),
    OUTPUT_SECOND_B_MSG("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개"),
    OUTPUT_FIRST_MSG("6개 일치 (2,000,000,000원) - %d개"),
    OUTPUT_STATICS_MSG("총 수익률은 %.1f%%입니다.");

    private final String message;

    ViewEnum(String msg) {
        this.message = msg;
    }

    public void print() {
        System.out.println(message);
    }

    public void printf(Object... args) {
        System.out.printf(message + "%n", args);
    }
}