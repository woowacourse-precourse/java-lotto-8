package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    @Test
    @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외가 발생한다")
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.of(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @DisplayName("로또 번호가 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, 46})
    void 로또_번호가_범위를_벗어나면_예외가_발생한다(int invalidNumber) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, invalidNumber);

        assertThatThrownBy(() -> Lotto.of(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @DisplayName("toString은 오름차순으로 정렬된 형태의 문자열을 반환한다.")
    @Test
    void toString은_오름차순으로_정렬된_형태의_문자열을_반환한다() {
        Lotto lotto = Lotto.of(List.of(6, 1, 4, 2, 5, 3));
        String result = lotto.toString();
        assertThat(result).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }

    @DisplayName("contains 메서드 테스트")
    @ParameterizedTest
    @CsvSource({
            "1,true",
            "3,true",
            "10,false",
            "0,false"
    })
    void contains_테스트(int number, boolean expected) {
        Lotto lotto = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.contains(number)).isEqualTo(expected);
    }


}
