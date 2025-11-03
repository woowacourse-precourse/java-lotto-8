package lotto.domain;

import static lotto.constant.ErrorMessage.NOT_POSITIVE_NUMBER;
import static lotto.constant.ErrorMessage.OUT_OF_RANGE_NUMBER;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.constant.LottoPolicy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("보너스 번호 테스트")
public class BonusNumberTest {

    @DisplayName("[예외] 양의 정수가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"0", "   -1 "})
    void 양의_정수가_아니면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> BonusNumber.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NOT_POSITIVE_NUMBER.getMessage());
    }

    @DisplayName("[예외] 1 ~ 45 범위를 벗어나면 예외가 발생한다")
    @Test
    void 번호가_1부터_45_범위를_벗어나면_예외가_발생한다() {
        // arrange
        String input = "  46";

        // act & assert
        assertThatThrownBy(() -> BonusNumber.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(OUT_OF_RANGE_NUMBER.getMessage(LottoPolicy.MIN_NUMBER, LottoPolicy.MAX_NUMBER));
    }
}
