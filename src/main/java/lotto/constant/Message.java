package lotto.constant;

public final class Message {

    private Message() {
    }

    /**
     * 입력 관련 메시지
     */
    public static final class Input {

        public static final String PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
        public static final String WINNING_NUMBERS = "\n당첨 번호를 입력해 주세요.";
        public static final String BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";

        private Input() {
        }
    }

    /**
     * 출력 관련 메시지
     */
    public static final class Output {

        public static final String PURCHASE_MESSAGE_FORMAT = "%n%d개를 구매했습니다.%n";
        public static final String STATISTICS_HEADER = "\n당첨 통계\n---";
        public static final String RANK_MATCH_RESULT_MESSAGE_FORMAT = "%s (%,d원) - %d개%n";
        public static final String PROFIT_RATE_MESSAGE_FORMAT = "총 수익률은 %s입니다.%n";

        private Output() {
        }
    }

    /**
     * 에러 메시지
     */
    public static final class Error {

        public static final String ERROR_PREFIX = "[ERROR] ";

        private Error() {
        }

        public static final class InputValidator {

            public static final String EMPTY_INPUT = "입력값이 비어 있습니다.";

            private InputValidator() {
            }
        }

        public static final class NumberUtil {

            public static final String NOT_INTEGER = "정수만 입력 가능합니다.";

            private NumberUtil() {
            }
        }

        public static final class Money {

            public static final String INVALID_AMOUNT = "구입 금액은 0원보다 커야 합니다.";
            public static final String INVALID_UNIT =
                    String.format("구입 금액은 %d원 단위로 입력해야 합니다.", LottoConstants.LOTTO_PRICE);

            private Money() {
            }
        }

        public static final class Lotto {

            public static final String DUPLICATE_NUMBER = "로또 번호는 중복될 수 없습니다.";
            public static final String INVALID_LOTTO_NUMBER_COUNT =
                    "로또는 " + LottoConstants.LOTTO_NUMBER_COUNT + "개의 번호를 가져야 합니다.";

            private Lotto() {
            }
        }

        public static final class LottoNumber {

            public static final String OUT_OF_RANGE =
                    String.format("로또 번호는 %d부터 %d 사이여야 합니다.",
                            LottoConstants.LOTTO_NUMBER_MIN, LottoConstants.LOTTO_NUMBER_MAX);

            private LottoNumber() {
            }
        }

        public static final class WinningLotto {

            public static final String DUPLICATE_BONUS_NUMBER = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

            private WinningLotto() {
            }
        }
    }
}
