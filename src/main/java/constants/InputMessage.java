package constants;


import static constants.MessageConstants.ERROR_HEADER;

public class InputMessage {
    static public final String INPUT_IS_NOT_INTEGER = String.format("%s숫자만 입력해주세요.", ERROR_HEADER);
    static public final String WRONG_DELIMITER = String.format("%s구분자는 쉽표(,)만 사용해주세요.", ERROR_HEADER);
    static public final String INPUT_CONTAINS_BLANKS = String.format("%s빈칸은 사용하실 수 없습니다..", ERROR_HEADER);
    static public final String ENTER_PRICE_MESSAGE = "구입금액을 입력해 주세요.";
    static public final String ENTER_WINNING_NUMBERS_MESSAGE = "당첨 번호를 입력해 주세요.";
    static public final String ENTER_BONUS_NUMBERS_MESSAGE = "보너스 번호를 입력해 주세요.";
}
