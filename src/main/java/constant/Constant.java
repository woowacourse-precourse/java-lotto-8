package constant;

public class Constant {
    public final class MessageConstants {
        public static final String INPUT_PURCHASE_PROMPT = "구입금액을 입력해 주세요.";
        public static final String INPUT_NUMBER_PROMPT = "당첨 번호를 입력해 주세요.";
        public static final String INPUT_BOUNS_NUMBER_PROMPT = "보너스 번호를 입력해 주세요.";
        public static final String OUTPUT_PROMPT = "\n%d개를 구매했습니다.";
        public static final String WINNING_STATISTICS = "\n당첨 통계\n---";
        public static final String YIELD_RESULT_PROMPT = "총 수익률은 %.1f%%입니다.\n";
    }
    public final class GameRuleConstants {
        public static final Integer LOTTO_PRICE = 1000;
        public static final String INPUT_DELIMITER = ",";
        public static final int LOTTO_RANGE_MIN = 1;
        public static final int LOTTO_RANGE_MAX = 45;
        public static final int INPUT_LOTTO_RANGE = 6;
        public static final int INPUT_BONUS_RANGE = 1;
        public static final String THREE_MATCHES = "3개 일치 (5,000원) -";
        public static final String FOUR_MATCHES = "4개 일치 (50,000원) -";
        public static final String FIVE_MATCHES = "5개 일치 (1,500,000원) -";
        public static final String FIVE_AND_BONUS_MATCHES = "5개 일치, 보너스 볼 일치 (30,000,000원) -";
        public static final String SIX_MATCHES = "6개 일치 (2,000,000,000원) -";
    }
    public final class ErrorConstants {
        public static final String NUMBER_RANGE_ERROR = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";
        public static final String INVALID_LOTTO_NUMBER_COUNT_ERROR = "[ERROR] 로또 번호는 6개여야 합니다.";
        public static final String INVALID_BONUS_NUMBER_COUNT_ERROR = "[ERROR] 보너스 번호는 1개여야 합니다.";
        public static final String PURCHASE_WORD_INPUT_ERROR = "[ERROR] 구매 금액은 숫자만 입력하셔야 합니다.";
        public static final String PURCHASE_THOUSAND_ERROR = "[ERROR] 1,000원 단위로 입력하셔야 합니다.";
        public static final String WINNING_NUMBER_NOT_NUMERIC_ERROR = "[ERROR] 당첨 번호는 숫자만 입력하셔야 합니다.";
        public static final String BONUS_NUMBER_NOT_NUMERIC_ERROR = "[ERROR] 보너스 번호는 숫자만 입력하셔야 합니다";
        public static final String PURCHASE_AMOUNT_MIN_ERROR = "[ERROR] 구매 금액은 1,000원 이상이어야 합니다.";
        public static final String ERROR_DUPLICATE_LOTTO_NUMBER ="[ERROR] 중복 번호는 허용되지 않습니다.";

    }
}
