package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoValidatorTest {
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입금액이_1000원단위가_아니면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateMoney("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 구입금액이_숫자가_아니면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateMoney("만원"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호 입력이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 당첨번호가_숫자가_아니면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,세,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호가 6개 미만이거나 초과하면 예외가 발생한다.")
    @Test
    void 당첨번호가_6개가_아니면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5,6,7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨번호_중복_예외() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스번호_범위_예외() {
        List<Integer> winning = List.of(1,2,3,4,5,6);
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("0", winning))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("46", winning))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호에 포함되어 있으면 예외가 발생한다.")
    @Test
    void 보너스번호_중복_예외() {
        List<Integer> winning = List.of(1,2,3,4,5,6);
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("6", winning))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
