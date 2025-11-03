package lotto.domain.model;

import lotto.constants.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningNumbersTest {

    @Test
    @DisplayName("보너스는 1 ~ 45 범위를 벗어나면 예외")
    void create_whenOutOfRangeBonusNumber_thenThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.BONUS_RANGE_INVALID);
    }

    @Test
    @DisplayName("보너스는 당첨 6개와 중복될 수 없음")
    void create_whenDuplicateBonusNumber_thenThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6),1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.BONUS_DUPLICATED);
    }
}
