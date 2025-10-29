package lotto.view;

public enum Message
{
    INIT("구입금액을 입력해 주세요."),
    AMOUNT("개를 구매했습니다."),
    WINNINGNUMBER("당첨 번호를 입력해 주세요."),
    BONUSNUMBER("보너스 번호를 입력해 주세요."),
    STATISTICS("당첨 통계"),
    SEPARATION("---"),
    MATCH3("3개 일치 (5,000원)"),
    MATCH4("4개 일치 (50,000원)"),
    MATCH5("5개 일치 (1,500,000원)"),
    MATCH5ANDBONUS("5개 일치, 보너스 볼 일치 (30,000,000원)"),
    MATCH6("6개 일치 (2,000,000,000원)"),
    NUMBER("개"),
    TOTAL("총 수익률은 "),
    PERCENT("%%입니다."),
    HYPHEN(" - "),
    OPENBRACKET("["),
    CLOSEBRACKET("]"),
    COMMA(", ");


    private final String message;

    Message(String message)
    {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }
}
