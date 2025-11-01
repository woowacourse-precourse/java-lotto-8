package lotto.constant;

public final class Message {

    private Message() {
    }

    public static final class Input {

        public static final String PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";

        private Input() {
        }
    }

    public static final class Error {

        private Error() {
        }

        public static final class InputValidator {

            public static final String EMPTY_INPUT = "[ERROR] 입력값이 비어 있습니다.";
            public static final String NOT_INTEGER = "[ERROR] 정수만 입력 가능합니다.";

            private InputValidator() {
            }
        }

        public static final class Money {

            public static final String INVALID_AMOUNT = "[ERROR] 구입 금액은 0원보다 커야 합니다.";
            public static final String INVALID_UNIT =
                    String.format("[ERROR] 구입 금액은 %d원 단위로 입력해야 합니다.", LottoConstants.LOTTO_PRICE);

            private Money() {
            }
        }
    }
}
