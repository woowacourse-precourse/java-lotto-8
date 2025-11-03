package lotto;

public enum Prompt {
    INPUT_BUDGET("구입금액을 입력해 주세요."),
    INPUT_WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    INPUT_BONUS_NUMBERS("보너스 번호를 입력해 주세요.");

    private final String message;

    Prompt(String prompt) {
        this.message = prompt;
    }

    public String getMessage() {
        return message;
    }
}
