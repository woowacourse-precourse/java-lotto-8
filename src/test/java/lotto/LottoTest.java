package lotto;

import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Lotto 클래스")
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

    @DisplayName("유효한 번호를 입력했을 시 객체 생성을 성공한다.")
    @Test
    void givenValidList() {
        // given
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);

        // when&then
        assertThatCode(() -> new Lotto(validNumbers))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Lotto 생성 시 번호가 오름차순으로 정렬된다")
    void givenUnsortedList() {
        // given
        List<Integer> unsortedNumbers = List.of(6, 5, 4, 3, 2, 1);
        List<Integer> expectedSortedNumbers = List.of(1, 2, 3, 4, 5, 6);

        // when
        Lotto lotto = new Lotto(unsortedNumbers);

        // then
        assertThat(lotto.getNumbers()).isEqualTo(expectedSortedNumbers);
    }

    @DisplayName("로또 번호가 1부터 45 사이의 숫자가 아닌 경우")
    @Test
    void givenOutOfRangeNumber() {
        // given
        List<Integer> outOfRangeNumbers = List.of(1,2,46,47,48,49);

        //when&then
        assertThatThrownBy(() -> new Lotto(outOfRangeNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("일치하는 번호가 하나도 없을때 0을 반환한다.")
    @Test
    void givenNoMatchingNumber() {
        // given
        int expectedCount = 0;

        Lotto testLotto = new Lotto(List.of(1,2,3,4,5,6));
        Lotto winningLotto = new Lotto(List.of(7,8,9,10,11,12));

        // when
        int matchCount = testLotto.countMatches(winningLotto);

        // then
        assertThat(matchCount).isEqualTo(expectedCount);
    }

    @DisplayName("일치하는 번호가 3개일 때 3을 반환한다.")
    @Test
    void givenThreeMatchingNumber() {
        // given
        int expectedCount = 3;

        Lotto testLotto = new Lotto(List.of(1,2,3,4,5,6));
        Lotto winningLotto = new Lotto(List.of(4,5,6,7,8,9));

        // when
        int matchCount = testLotto.countMatches(winningLotto);

        // then
        assertThat(matchCount).isEqualTo(expectedCount);
    }

    @DisplayName("번호가 모두 일치할 때 6을 반환한다.")
    @Test
    void givenAllMatchingNumber() {
        // given
        int expectedCount = 6;

        Lotto testLotto = new Lotto(List.of(1,2,3,4,5,6));
        Lotto winningLotto = new Lotto(List.of(1,2,3,4,5,6));

        // when
        int matchCount = testLotto.countMatches(winningLotto);

        // then
        assertThat(matchCount).isEqualTo(expectedCount);
    }
}
