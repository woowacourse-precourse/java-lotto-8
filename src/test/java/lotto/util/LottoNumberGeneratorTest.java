package lotto.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoNumberGeneratorTest {

    @Test
    void 로또_번호_6개_생성_테스트() {
        List<Integer> numbers = LottoNumberGenerator.generate();

        assertThat(numbers.size()).isEqualTo(6);
    }

    @Test
    void 로또_번호_범위_예외_테스트() {
        List<Integer> invalidNumbers = List.of(0, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> invalidNumbers.forEach(
                n -> InputValidator.validateRange(n, "로또 번호는 1부터 45 사이의 숫자여야 합니다.")
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이의 숫자여야 합니다");
    }

    @Test
    void 로또_번호_정상_입력_테스트() {
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);

        InputValidator.validateDuplicate(validNumbers, "로또 번호는 중복될 수 없습니다.");

        assertThat(validNumbers.size()).isEqualTo(6);
    }

    @Test
    void 로또_번호_오름차순_정렬_테스트() {
        List<Integer> numbers = LottoNumberGenerator.generate();

        for (int i = 0; i < numbers.size() - 1; i++) {
            assertThat(numbers.get(i)).isLessThan(numbers.get(i + 1));
        }
    }
}