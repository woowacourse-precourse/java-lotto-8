package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

    @DisplayName("로또 번호가 6개이면 생성된다")
    @Test
    void 로또_번호가_6개이면_생성된다() {
        // Given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // When
        Lotto lotto = new Lotto(numbers);

        // Then
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @DisplayName("로또 번호에 중복이 없으면 예외가 발생하지 않는다")
    @Test
    void 로또_번호에_중복이_없으면_예외가_발생하지_않는다() {
        // Given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // When & Then
        assertThatCode(() -> new Lotto(numbers))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또 번호가 6개이고 중복이 없으면 로또가 생성된다")
    @Test
    void 로또_번호가_6개이고_중복이_없으면_로또가_생성된다() {
        // Given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // When
        Lotto lotto = new Lotto(numbers);

        // Then
        assertThat(lotto.getNumbers()).containsExactlyElementsOf(numbers);
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @Test
    void 로또_번호가_1부터_45범위를_벗어나면_예외가_발생한다() {
        // Given
        List<Integer> invalidNumbers = List.of(0, 2, 3, 4, 5, 6);

        // When & Then
        assertThatThrownBy(() -> new Lotto(invalidNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
    }

    @DisplayName("createOneLottoTicket으로 생성된 로또는 6개의 고유한 번호를 가진다")
    @Test
    void createOneLottoTicket으로_생성된_로또는_6개의_고유한_번호를_가진다() {
        // When
        Lotto lotto = Lotto.createOneLottoTicket();

        // Then
        assertThat(lotto.getNumbers()).hasSize(6);
        assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
        assertThat(lotto.getNumbers())
                .allMatch(num -> num >= 1 && num <= 45);
    }

    @DisplayName("6개 번호가 모두 일치하면 1등을 반환한다")
    @Test
    void 여섯_개_번호_모두_일치하면_1등을_반환한다() {
        // Given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new BonusNumber(7, new Lotto(List.of(1, 2, 3, 4, 5, 6)))
        );

        // When
        Rank rank = lotto.getRank(winningNumbers);

        // Then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }
}
