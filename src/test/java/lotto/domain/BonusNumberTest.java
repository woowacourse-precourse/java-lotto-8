package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BonusNumberTest {
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        // Given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int duplicateInput = 6;

        // When & Then
        assertThatThrownBy(() -> new BonusNumber(duplicateInput, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("보너스 번호는 당첨 번호와 중복될 수 없습니다");
    }

    @DisplayName("보너스 번호가 1에서 45 범위를 벗어나면 예외가 발생한다")
    @Test
    void 보너스_번호가_1에서_45_범위를_벗어나면_예외가_발생한다() {
        // Given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int outOfRangeInput = 46;

        // When & Then
        assertThatThrownBy(() -> new BonusNumber(outOfRangeInput, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
    }

    @DisplayName("보너스 번호가 1에서 45 사이이고 당첨 번호와 중복되지 않으면 생성된다")
    @Test
    void 보너스_번호가_1에서_45_사이이고_당첨_번호와_중복되지_않으면_생성된다() {
        // Given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // When
        BonusNumber bonusNumber = new BonusNumber(7, winningNumbers);

        // Then
        assertThat(bonusNumber.getNumber()).isEqualTo(7);
    }

    @DisplayName("보너스 번호가 유효하면 예외가 발생하지 않는다")
    @Test
    void 보너스_번호가_유효하면_예외가_발생하지_않는다() {
        // Given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // When & Then
        assertThatCode(() -> new BonusNumber(7, winningNumbers))
                .doesNotThrowAnyException();
    }
}
