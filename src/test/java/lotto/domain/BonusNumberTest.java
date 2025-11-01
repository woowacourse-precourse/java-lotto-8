package lotto.domain;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThat;

public class BonusNumberTest {
    private static final int BONUS_NUMBER_MAX = 45;
    private static final int BONUS_NUMBER_MIN = 1;
    private static final int BONUS_NUMBER_HIGHER_THAN_MAX = 46;
    private static final int BONUS_NUMBER_LOWER_THAN_MIN = 0;
    private static final int BONUS_NUMBER_IN_RANGE_ONE_TO_FORTYFIVE_VALID = 30;

    // 예외 케이스
    @Test
    @DisplayName("보너스 번호가 1보다 작으면 예외가 발생한다.")
    void bonusNumber_lessThanOne_throwsException() {
        // When / Then
        assertThatThrownBy(() -> new BonusNumber(BONUS_NUMBER_LOWER_THAN_MIN))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스 번호가 45보다 크면 예외가 발생한다.")
    void bonusNumber_greaterThanFortyFive_throwsException() {
        // When / Then
        assertThatThrownBy(() -> new BonusNumber(BONUS_NUMBER_HIGHER_THAN_MAX))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 정상 케이스
    @Test
    @DisplayName("보너스 번호는 1부터 45사이여야 한다.")
    void bonusNumber_inRangeOneToFortyFive_isValid() {
        // Given
        BonusNumber number = new BonusNumber(BONUS_NUMBER_IN_RANGE_ONE_TO_FORTYFIVE_VALID);
        // When / Then
        assertThat(number.getNumber())
                .isBetween(BONUS_NUMBER_MIN, BONUS_NUMBER_MAX);

    }
}
