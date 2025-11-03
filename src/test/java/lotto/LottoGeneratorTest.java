package lotto;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @DisplayName("로또를 생성할 수 있다.")
    @Test
    void 로또를_생성할_수_있다() {
        Lotto lotto = LottoGenerator.generate();
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @DisplayName("생성된 로또 번호가 1부터 45 사이의 숫자이다.")
    @Test
    void 생성된_로또_번호가_1부터_45_사이의_숫자이다() {
        Lotto lotto = LottoGenerator.generate();
        List<Integer> numbers = lotto.getNumbers();
        for (Integer number : numbers) {
            assertThat(number).isBetween(1, 45);
        }
    }

    @DisplayName("생성된 로또 번호가 오름차순으로 정렬되어 있다.")
    @Test
    void 생성된_로또_번호가_오름차순으로_정렬되어_있다() {
        Lotto lotto = LottoGenerator.generate();
        List<Integer> numbers = lotto.getNumbers();
        for (int i = 0; i < numbers.size() - 1; i++) {
            assertThat(numbers.get(i)).isLessThan(numbers.get(i + 1));
        }
    }

    @DisplayName("생성된 로또 번호에 중복이 없다.")
    @Test
    void 생성된_로또_번호에_중복이_없다() {
        Lotto lotto = LottoGenerator.generate();
        List<Integer> numbers = lotto.getNumbers();
        long distinctCount = numbers.stream().distinct().count();
        assertThat(distinctCount).isEqualTo(numbers.size());
    }
}