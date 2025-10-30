package lotto;

import lotto.domain.Lotto;
import lotto.view.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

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
    @DisplayName("검증")
    class 검증
    {
        @ParameterizedTest
        @MethodSource("normalNumbers")
        @DisplayName("정상 입력")
        void 정상_입력(List<Integer> inputs)
        {
            assertThatCode(() -> new Lotto(inputs))
                    .doesNotThrowAnyException();
        }

        static Stream<List<Integer>> normalNumbers()
        {
            return Stream.of(
                    Arrays.asList(1, 2, 3, 4, 5, 6),
                    Arrays.asList(23, 3, 4, 34, 12, 43),
                    Arrays.asList(1, 23, 32, 24, 33, 12)
            );
        }

        //번호 갯수
        @ParameterizedTest
        @MethodSource("invalidSizeLottoNumbers")
        @DisplayName("6개가 아닌 경우 예외")
        void 개수_검증(List<Integer> numbers) {
            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.NOTSIX.getMessage());
        }

        static Stream<List<Integer>> invalidSizeLottoNumbers()
        {
            return Stream.of(
                    Arrays.asList(1, 2, 3, 4, 5),
                    Arrays.asList(1, 2, 3, 4, 5, 6, 7),
                    Arrays.asList(1)
            );
        }

        //범위 검증
        @Test
        @DisplayName("범위 밖 숫자 예외")
        void 범위_검증()
        {
            assertThatThrownBy(() -> new Lotto(Arrays.asList(0, 2, 3, 4, 5, 6)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.NOTINRANGE.getMessage());
        }

        //중복 검증
        @Test
        @DisplayName("중복 숫자 예외")
        void 중복_검증()
        {
            assertThatThrownBy(() -> new Lotto(Arrays.asList(1, 1, 3, 4, 5, 6)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.DUPLICATION.getMessage());
        }
    }

    //오름차순 정렬 검증
    @Test
    @DisplayName("로또 번호가 오름차순으로 정렬됨")
    void 정렬_확인()
    {
        Lotto lotto = new Lotto(Arrays.asList(6, 3, 1, 5, 2, 4));
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    //번호 비교 검증
    @Nested
    @DisplayName("당첨 번호 비교")
    class 당첨_번호_비교
    {
        @Test
        @DisplayName("일치하는 번호 개수 반환")
        void 일치_개수_계산()
        {
            Lotto myLotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
            Lotto winningLotto = new Lotto(Arrays.asList(1, 2, 3, 7, 8, 9));

            int matches = myLotto.countMatches(winningLotto);

            assertThat(matches).isEqualTo(3);
        }

        @Test
        @DisplayName("6개 모두 일치")
        void 모두_일치()
        {
            Lotto myLotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
            Lotto winningLotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));

            int matches = myLotto.countMatches(winningLotto);

            assertThat(matches).isEqualTo(6);
        }

        @Test
        @DisplayName("하나도 일치하지 않음")
        void 일치_없음()
        {
            Lotto myLotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
            Lotto winningLotto = new Lotto(Arrays.asList(11, 12, 13, 14, 15, 16));

            int matches = myLotto.countMatches(winningLotto);

            assertThat(matches).isEqualTo(0);
        }
    }

    //보너스 번호 검증
    @Nested
    @DisplayName("보너스 번호 검사")
    class 보너스_번호_검사
    {
        @Test
        @DisplayName("보너스 번호 포함")
        void 보너스_번호_포함()
        {
            Lotto lotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
            assertThat(lotto.contains(3)).isTrue();
        }

        @Test
        @DisplayName("보너스 번호 미포함")
        void 보너스_번호_미포함()
        {
            Lotto lotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
            assertThat(lotto.contains(7)).isFalse();
        }
    }
}
