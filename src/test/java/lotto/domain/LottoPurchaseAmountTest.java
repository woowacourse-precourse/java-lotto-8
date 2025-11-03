package lotto.domain;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class LottoPurchaseAmountTest {
    @Test
    void 금액이_1000원_단위면_정상적으로_로또를_생성한다() {
        LottoPurchaseAmount amount = LottoPurchaseAmount.from("5000");
        assertThat(amount.calculateLottoCount()).isEqualTo(5);
    }

    @Test
    void 금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoPurchaseAmount.from("5500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.ERROR_INVALID_PURCHASE_AMOUNT);
    }

    @Test
    void 구입금액이_음수이면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoPurchaseAmount.from("-1000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.ERROR_PURCHASE_AMOUNT_NEGATIVE);
    }

    @ParameterizedTest
    @NullAndEmptySource
    void 구입금액이_널이거나_빈_문자열이면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> LottoPurchaseAmount.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.ERROR_PURCHASE_AMOUNT_NOT_NUMBER);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", " ", "1.5"})
    void 구입금액이_숫자가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> LottoPurchaseAmount.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.ERROR_PURCHASE_AMOUNT_NOT_NUMBER);
    }

}
