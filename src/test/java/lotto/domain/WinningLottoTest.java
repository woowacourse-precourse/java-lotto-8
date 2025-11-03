package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinningLottoTest {
    @Test
    @DisplayName("당첨 번호와 보너스 번호가 중복되면 예외가 발생한다")
    void 당첨_번호와_보너스_번호가_중복되면_예외가_발생한다() {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(6);

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6})
    @DisplayName("보너스 번호가 당첨 번호 중 하나와 같으면 예외가 발생한다")
    void 보너스_번호가_당첨_번호_중_하나와_같으면_예외가_발생한다(int duplicateNumber) {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(duplicateNumber);

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
