package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningNumbersTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7), 3))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 5), 3))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호와 보너스 번호가 중복이 되면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_보너스_번호가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 5), 3))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호 목록에 0 이하 또는 46 이상 숫자가 있으면 예외가 발생한다.")
    @ParameterizedTest
    @MethodSource("invalidLottoNumbers")
    void 로또_번호의_범위를_넘어가면_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> new WinningNumbers(numbers, 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    static Stream<List<Integer>> invalidLottoNumbers() {
        return Stream.of(
                List.of(0, 2, 3, 4, 5, 6),
                List.of(1, 2, 3, 4, 5, 46),
                List.of(-1, 10, 20, 30, 40, 45)
        );
    }

    @DisplayName("보너스 번호에 0 이하 또는 46 이상 숫자가 있으면 예외가 발생한다.")
    @ParameterizedTest
    @MethodSource("invalidBonusNumbers")
    void 보너스_번호의_범위를_넘어가면_예외가_발생한다(int bonusNumber) {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 3, 5, 7, 9, 11), bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    static Stream<Integer> invalidBonusNumbers() {
        return Stream.of(-1, 0, 47);
    }


}
