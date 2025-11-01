package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoTest {

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_6개_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource({
            "'1,2,3,4,5,6', 6",
            "'1,2,3,4,5,45', 5",
            "'1,2,3,4,44,45', 4",
            "'1,2,3,43,44,45', 3",
            "'1,2,42,43,44,45', 2",
            "'1,41,42,43,44,45', 1",
            "'40,41,42,43,44,45', 0"
    })
    void 로또_번호_일치여부_카운팅_테스트(String prizeNumbersString, int matches) {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> prizeNumbers = Arrays.stream(prizeNumbersString.split(","))
                .map(Integer::parseInt)
                .toList();

        // when
        int matchesCount = lotto.countMatches(prizeNumbers);

        // then
        assertThat(matchesCount).isEqualTo(matches);
    }

    @ParameterizedTest
    @CsvSource({
            "3, true",
            "7, false"
    })
    void 보너스_번호_검증_테스트(int bonusNumber, boolean hasBonusNumber) {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when, then
        assertThat(lotto.contains(bonusNumber)).isEqualTo(hasBonusNumber);
    }

    @Test
    void 로또_번호_문자열_변환_테스트() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        String str = lotto.toString();

        // then
        assertThat(str).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }
}
