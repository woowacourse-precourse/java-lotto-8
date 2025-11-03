package lotto.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {
    @Test
    @DisplayName("구매 금액이 1000원 단위가 아니면 예외가 발생한다")
    void 구매_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.parsePurchaseAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구매 금액은 1,000원 단위로 입력해 주세요.");
    }

    @Test
    @DisplayName("구매 금액이 1000원 미만이면 예외가 발생한다")
    void 구매_금액이_1000원_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.parsePurchaseAmount("500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구매 금액은 1,000원 이상이어야 합니다.");
    }

    @Test
    @DisplayName("구매 금액이 숫자가 아니면 예외가 발생한다")
    void 구매_금액이_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.parsePurchaseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자를 입력해 주세요.");
    }

    @Test
    @DisplayName("당첨 번호를 파싱한다")
    void 당첨_번호를_파싱한다() {
        List<Integer> numbers = InputValidator.parseWinningNumbers("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("보너스 번호를 파싱한다")
    void 보너스_번호를_파싱한다() {
        int bonusNumber = InputValidator.parseBonusNumber("7");
        assertThat(bonusNumber).isEqualTo(7);
    }

    @Test
    @DisplayName("보너스 번호가 범위를 벗어나면 예외가 발생한다")
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.parseBonusNumber("46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }
}

