package lotto.enums;

public enum Message {
    INIT("구입금액을 입력해 주세요."),
    COUNTING("개를 구매했습니다."),
    WINNING("당첨 번호를 입력해 주세요."),
    BONUS("보너스 번호를 입력해 주세요."),
    RESULT_HEADER("당첨 통계"),
    RESULT_DIVIDER("---"),
    MATCH_THREE("3개 일치 (5,000원) - "),
    MATCH_FOUR("4개 일치 (50,000원) - "),
    MATCH_FIVE("5개 일치 (1,500,000원) - "),
    MATCH_FIVE_BONUS("5개 일치, 보너스 볼 일치 (30,000,000원) - "),
    MATCH_SIX("6개 일치 (2,000,000,000원) - "),
    COUNT_SUFFIX("개"),
    RATE_OF_RETURN("총 수익률은 "),
    RATE_SUFFIX("%입니다."),
    ;

    private final String value;

    private Message(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}