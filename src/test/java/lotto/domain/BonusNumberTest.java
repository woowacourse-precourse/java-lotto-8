package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BonusNumberTest {

    @DisplayName("유효한 보너스 번호를 정상적으로 생성한다.")
    @Test
    void 유효한_보너스_번호를_정상적으로_생성한다() {
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        BonusNumber bonusNumber = BonusNumber.from("7", winningNumbers);
        
        assertThat(bonusNumber.getNumber()).isEqualTo(7);
    }

    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void 보너스_번호가_숫자가_아니면_예외가_발생한다() {
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        
        assertThatThrownBy(() -> BonusNumber.from("a", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("보너스 번호가 1부터 45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스_번호가_1부터_45_범위를_벗어나면_예외가_발생한다() {
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        
        assertThatThrownBy(() -> BonusNumber.from("46", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        
        assertThatThrownBy(() -> BonusNumber.from("6", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

