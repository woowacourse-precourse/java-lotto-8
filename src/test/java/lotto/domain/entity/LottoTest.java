package lotto.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.stream.Stream;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoTest {

    static Stream<List<Integer>> 사이즈_잘못된_케이스() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5),
                List.of(1, 2, 3, 4, 5, 6, 7)
        );
    }
    @ParameterizedTest(name = "로또 번호가 6개가 아니면 예외: {0}")
    @MethodSource("사이즈_잘못된_케이스")
    @DisplayName("로또 번호가 6개가 아니면 예외가 발생한다.")
    void 로또_번호가_6개가_아니면_예외(List<Integer> input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(input))
                .withMessageStartingWith(ErrorMessage.LOTTO_SIZE_INVALID.toString());
    }

    @ParameterizedTest(name = "범위 밖 숫자 포함: {0}")
    @ValueSource(ints = {0, 46, -1, 100})
    @DisplayName("로또 번호에 범위를 벗어난 숫자가 포함되면 예외")
    void 로또_번호가_범위를_벗어나면_예외(int bad) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, bad)))
                .withMessageStartingWith(ErrorMessage.LOTTO_RANGE_INVALID.toString());
    }

    @Test
    @DisplayName("로또 번호에 중복이 있으면 예외가 발생한다.")
    void 로또_번호_중복이면_예외() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(List.of(1, 1, 2, 3, 4, 5)))
                .withMessageStartingWith(ErrorMessage.LOTTO_DUPLICATED.toString());
    }

    @Test
    @DisplayName("로또 번호는 내부적으로 오름차순 정렬하여 보관한다.")
    void 로또_번호_오름차순_정렬() {
        Lotto lotto = new Lotto(List.of(8, 3, 5, 1, 22, 14));
        assertThat(lotto.getNumbers()).containsExactly(1, 3, 5, 8, 14, 22);
    }
}