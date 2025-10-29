package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import validator.Validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매 금액이 1,000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구매_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(3500))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @DisplayName("구매 금액이 0원 이하이면 예외가 발생한다.")
    @Test
    void 구매_금액이_0원_이하일경우_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
