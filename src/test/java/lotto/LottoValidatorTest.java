package lotto;

import java.util.List;
import java.util.Set;
import lotto.domain.constant.Errors;
import lotto.validator.LottoValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoValidatorTest {
    @Test
    @DisplayName("로또 번호가 1-45 사이가 아닐 경우 에러가 터진다.")
    void 로또_번호_범위_벗어날_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(List.of(0, 1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.NUMBER_RANGE);
    }

    @Test
    @DisplayName("로또 번호가 6개가 아닐 경우 에러가 터진다.")
    void 로또_번호_6개_아닐_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(List.of(6)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.NUMBER_SIZE);
    }

    @Test
    @DisplayName("구입 금액이 1000원 미만일 경우 에러가 터진다.")
    void 구입_금액_1000원_미만일_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateMoney(10))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.MONEY_MIN);
    }

    @Test
    @DisplayName("구입 금액이 1000단위가 아닐 시 에러가 터진다.")
    void 구입_금액이_1000단위가_아닐_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateMoney(1500))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.MONEY_UNIT);
    }

    @Test
    @DisplayName("로또 번호는 중복될 경우 에러가 터진다.")
    void 로또_번호_중복될_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(List.of(1, 2, 3, 4, 5, 5)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.NUMBER_DUPLICATE);
    }

    @Test
    @DisplayName("당첨 번호 및 보너스 번호 검증 -> 1-45 사이가 아닐 경우 에러가 터진다.")
    void 당첨_및_보너스_번호_범위_벗어날_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers(List.of(1, 2, 3, 4, 46, 5)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_BONUS_NUMBER_RANGE);

        assertThatThrownBy(() -> LottoValidator.validateWinningAndBonusNumbers(Set.of(1, 2, 3, 4, 5, 46), 0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_BONUS_NUMBER_RANGE);
    }

    @Test
    @DisplayName("당첨 번호 검증 -> 6개 아닐 시 에러가 터진다.")
    void 당첨_번호_6개_아닐_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers(List.of(1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_NUMBER_SIZE);
    }

    @Test
    @DisplayName("당첨 번호 검증 -> 당첨번호가 중복될 경우 에러가 터진다.")
    void 당첨_번호_중복될_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers(List.of(1, 2, 3, 5, 5, 6)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_NUMBER_DUPLICATE);
    }

    @Test
    @DisplayName("당첨 및 보너스 번호 검증 -> 당첨 번호와 보너스 번호 동일 시 에러가 터진다.")
    void 당첨_보너스_번호_동일할_경우_에러가_터진다() {
        assertThatThrownBy(() -> LottoValidator.validateWinningAndBonusNumbers(Set.of(1, 2, 3, 4, 5, 6), 6))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_BONUS_DUPLICATE);
    }
}
