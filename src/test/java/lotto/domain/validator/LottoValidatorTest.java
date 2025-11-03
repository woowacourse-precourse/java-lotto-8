package lotto.domain.validator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidatorTest {

    @Test
    void 구매금액이_1000원단위가_아니면_예외() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmount(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1000원 단위");
    }

    @Test
    void 로또번호가_6개가_아니면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @Test
    void 번호가_1에서_45_범위를_벗어나면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    void 번호가_중복되면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(List.of(1, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    void 보너스번호가_당첨번호와_중복되면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber(3, List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("보너스 번호");
    }
}