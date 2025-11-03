package lotto;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoGameConstants;
import lotto.util.LottoValidator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

class LottoValidatorTest {

    @Test
    void 구매금액이_0이면_예외() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_POSITIVE);
    }

    @Test
    void 구매금액이_음수이면_예외() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(-5000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_POSITIVE);
    }

    @Test
    void 구매금액이_1000원단위가_아니면_예외_2500() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(2500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_DIVISIBLE);
    }

    @Test
    void 구매금액이_1000원단위가_아니면_예외_1001() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(1001))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_DIVISIBLE);
    }

    @Test
    void 구매금액_정상입력_1000원_예외없음() {
        assertThatCode(() -> LottoValidator.validatePurchaseAmountRules(LottoGameConstants.LOTTO_PRICE))
                .doesNotThrowAnyException();
    }

    @Test
    void 구매금액_정상입력_5000원_예외없음() {
        assertThatCode(() -> LottoValidator.validatePurchaseAmountRules(5000))
                .doesNotThrowAnyException();
    }

    @Test
    void 구매금액_정상입력_12000원_예외없음() {
        assertThatCode(() -> LottoValidator.validatePurchaseAmountRules(12000))
                .doesNotThrowAnyException();
    }

    @Test
    void 로또번호가_6개가_아니면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbersRules(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_COUNT_INVALID);
    }

    @Test
    void 로또번호가_1보다_작으면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbersRules(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_OUT_OF_RANGE);
    }

    @Test
    void 로또번호가_45보다_크면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbersRules(List.of(46, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_OUT_OF_RANGE);
    }

    @Test
    void 로또번호에_중복이_있으면_예외() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbersRules(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_DUPLICATED);
    }

    @Test
    void 로또번호가_정상이면_예외없음() {
        assertThatCode(() -> LottoValidator.validateLottoNumbersRules(List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();
    }

    @Test
    void 보너스번호가_1보다_작으면_예외() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 0;

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateBonusNumberRules(bonusNumber, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_OUT_OF_RANGE);
    }

    @Test
    void 보너스번호가_45보다_크면_예외() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 46;

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateBonusNumberRules(bonusNumber, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_OUT_OF_RANGE);
    }

    @Test
    void 보너스번호가_당첨번호와_중복되면_예외() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 6; // 중복

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateBonusNumberRules(bonusNumber, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.BONUS_NUMBER_DUPLICATED);
    }

    @Test
    void 보너스번호가_정상이면_예외없음() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        // when & then
        assertThatCode(() -> LottoValidator.validateBonusNumberRules(bonusNumber, winningNumbers))
                .doesNotThrowAnyException();
    }
}