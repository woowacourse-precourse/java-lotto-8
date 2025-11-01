package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class PayAmountTest {

    @DisplayName("구매 금액이 1000원단위가 아니면 예외가 발생한다.")
    @Test
    void 금액_잔돈_예외() {
        assertThatThrownBy(() -> new PayAmount(1111))
                .isInstanceOf(IllegalArgumentException.class);
    }

}