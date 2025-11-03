package lotto.presentation.view;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.presentation.ErrorMessages;
import org.junit.jupiter.api.Test;

class ErrorMessagesTest {

    @Test
    void 파싱메시지() {
        String message = ErrorMessages.NOT_MULTIPLE_OF_LOTTO_PRICE.toMessage(1000);

        assertThat(message).isEqualTo("로또의 금액은 1000원 단위여야 합니다.");
    }
}