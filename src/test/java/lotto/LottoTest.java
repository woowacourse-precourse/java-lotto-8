package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @MethodSource("invalidRangeNumbers")
    void 로또_번호가_범위를_벗어나면_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호와 일치하는 개수를 정확히 반환한다.")
    @Test
    void getMatchCountTest() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 7, 8, 9);

        // when
        int matchCount = lotto.getMatchCount(winningNumbers);

        // then
        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("보너스 번호 포함 여부를 정확히 반환한다.")
    @Test
    void hasBonusTest() {
        // given
        Lotto lottoWithBonus = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto lottoWithoutBonus = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        // when & then
        assertThat(lottoWithBonus.hasBonus(bonusNumber)).isTrue();
        assertThat(lottoWithoutBonus.hasBonus(bonusNumber)).isFalse();
    }

    static Stream<List<Integer>> invalidRangeNumbers() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5, 46), // 45 초과
                List.of(0, 1, 2, 3, 4, 5)  // 1 미만
        );
    }
}