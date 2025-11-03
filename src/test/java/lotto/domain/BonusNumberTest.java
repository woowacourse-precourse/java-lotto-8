package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BonusNumberTest {
    @ParameterizedTest
    @ValueSource(ints = {-1, 0, -10, -100})
    @DisplayName("보너스 번호가 최소값(1)보다 작으면 예외가 발생한다")
    void 보너스_번호가_최소값보다_작으면_예외가_발생한다(int value) {
        assertThatThrownBy(() -> new BonusNumber(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {46, 47, 50, 100})
    @DisplayName("보너스 번호가 최대값(45)보다 크면 예외가 발생한다")
    void 보너스_번호가_최대값보다_크면_예외가_발생한다(int value) {
        assertThatThrownBy(() -> new BonusNumber(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10, 23, 30, 45})
    @DisplayName("유효한 범위(1~45)의 보너스 번호로 객체를 생성할 수 있다")
    void 유효한_범위의_보너스_번호로_객체를_생성할_수_있다(int value) {
        // when
        BonusNumber bonusNumber = new BonusNumber(value);

        // then
        assertThat(bonusNumber.getNumber()).isEqualTo(value);
    }

    @Test
    @DisplayName("getNumber 메서드는 생성 시 입력한 번호를 반환한다")
    void getNumber_메서드는_생성_시_입력한_번호를_반환한다() {
        // given
        int number = 7;
        BonusNumber bonusNumber = new BonusNumber(number);

        // when
        int result = bonusNumber.getNumber();

        // then
        assertThat(result).isEqualTo(number);
    }
}
