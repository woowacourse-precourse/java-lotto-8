package lotto.view;

public enum ErrorMessage
{
    ERROR("[ERROR]"),
    EMPTYINPUT("빈 문자열이 입력 되었습니다."),
    DUPLICATIONBONUS("입력한 보너스 번호는 중복되었습니다."),
    NEGATIVE("입력한 금액은 양수여야 합니다."),
    NOTSIX("입력 받은 숫자가 6개가 아닙니다."),
    NOTINT("숫자 입력이 아닌 문자가 입력되었습니다."),
    DUPLICATION("입력받은 숫자가 중복되었습니다."),
    NOTINRANGE("로또 번호는 1에서 45사이의 숫자를 입력해야 합니다."),
    ASKREPEAT("다시 입력해 주십시오."),
    THOUSAND("입력은 1,000원 단위여야 합니다.");

    private final String message;

    ErrorMessage(String message)
    {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }
}
