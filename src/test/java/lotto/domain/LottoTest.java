package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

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

    @Nested
    @DisplayName("Lotto 객체 생성은")
    class LottoCreation {

        @Test
        @DisplayName("정상적인 6개 숫자로 성공해야 한다.")
        void createLotto_Success() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
            Lotto lotto = new Lotto(numbers);
            assertThat(lotto).isNotNull();
        }

        @Test
        @DisplayName("로또 번호의 개수가 6개가 아니면(많으면) 예외가 발생한다.")
        void createLotto_Fail_OverSize() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        @Test
        @DisplayName("로또 번호의 개수가 6개가 아니면(적으면) 예외가 발생한다.")
        void createLotto_Fail_UnderSize() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5);

            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        @Test
        @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
        void createLotto_Fail_Duplicates() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5, 5);

            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 로또 번호를 중복으로 선택할 수 없습니다.");
        }

        @Test
        @DisplayName("로또 번호가 45보다 크면 예외가 발생한다.")
        void createLotto_Fail_OverRange() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5, 46);

            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 각 로또 번호는 1 이상 45 이하여야 합니다.");
        }

        @Test
        @DisplayName("로또 번호가 1보다 작으면 예외가 발생한다.")
        void createLotto_Fail_UnderRange() {
            List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5);

            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 각 로또 번호는 1 이상 45 이하여야 합니다.");
        }
    }

    @Nested
    @DisplayName("getNumbers 메서드는")
    class GetNumbers {

        @Test
        @DisplayName("입력 순서와 관계없이 항상 오름차순으로 정렬된 리스트를 반환한다.")
        void getNumbers_ReturnsSortedList() {
            List<Integer> unsortedNumbers = List.of(6, 5, 4, 3, 2, 1);
            Lotto lotto = new Lotto(unsortedNumbers);

            List<Integer> sortedNumbers = lotto.getNumbers();

            assertThat(sortedNumbers).containsExactly(1, 2, 3, 4, 5, 6);
        }
    }

    @Nested
    @DisplayName("compare 메서드는")
    class Compare {

        private final Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        @Test
        @DisplayName("6개 일치 시 Rank.FIRST를 반환한다.")
        void compare_ReturnsFirst() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            int bonusNumber = 7;
            assertThat(userLotto.compare(winningLotto, bonusNumber)).isEqualTo(Rank.FIRST);
        }

        @Test
        @DisplayName("5개 일치 + 보너스 일치 시 Rank.SECOND를 반환한다.")
        void compare_ReturnsSecond() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
            int bonusNumber = 7;
            assertThat(userLotto.compare(winningLotto, bonusNumber)).isEqualTo(Rank.SECOND);
        }

        @Test
        @DisplayName("5개 일치 + 보너스 불일치 시 Rank.THIRD를 반환한다.")
        void compare_ReturnsThird() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
            int bonusNumber = 7;
            assertThat(userLotto.compare(winningLotto, bonusNumber)).isEqualTo(Rank.THIRD);
        }

        @Test
        @DisplayName("4개 일치 시 Rank.FOURTH를 반환한다.")
        void compare_ReturnsFourth() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));
            int bonusNumber = 7;
            assertThat(userLotto.compare(winningLotto, bonusNumber)).isEqualTo(Rank.FOURTH);
        }

        @Test
        @DisplayName("3개 일치 시 Rank.FIFTH를 반환한다.")
        void compare_ReturnsFifth() {
            Lotto userLotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
            int bonusNumber = 7;
            assertThat(userLotto.compare(winningLotto, bonusNumber)).isEqualTo(Rank.FIFTH);
        }

        @Test
        @DisplayName("2개 이하 일치 시 Rank.MISS를 반환한다.")
        void compare_ReturnsMiss() {
            Lotto userLotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));
            int bonusNumber = 7;
            assertThat(userLotto.compare(winningLotto, bonusNumber)).isEqualTo(Rank.MISS);
        }
    }
}
