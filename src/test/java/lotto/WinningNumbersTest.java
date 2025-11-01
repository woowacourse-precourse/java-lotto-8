package lotto;

import lotto.model.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @Test
    @DisplayName("올바른 당첨 번호와 보너스 번호로 객체를 생성한다")
    void 올바른_당첨_번호와_보너스_번호로_객체를_생성한다() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        
        WinningNumbers numbers = new WinningNumbers(winningNumbers, bonusNumber);
        
        assertThat(numbers).isNotNull();
    }
    
    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    void 당첨_번호가_6개가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
        
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @Test
    @DisplayName("당첨 번호에 중복이 있으면 예외가 발생한다")
    void 당첨_번호에_중복이_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @DisplayName("당첨 번호가 1-45 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, 46, 50})
    void 당첨_번호가_범위를_벗어나면_예외가_발생한다(int invalidNumber) {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, invalidNumber), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @DisplayName("보너스 번호가 1-45 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, 46, 50})
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다(int invalidBonusNumber) {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), invalidBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @Test
    @DisplayName("로또와 비교하여 당첨 등수를 반환한다")
    void 로또와_비교하여_당첨_등수를_반환한다() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 5개 일치 + 보너스
        
        WinningRank rank = winningNumbers.calculateRank(lotto);
        
        assertThat(rank).isEqualTo(WinningRank.SECOND);
    }
}