package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @Test
    @DisplayName("로또 생성기는 6개의 번호를 생성한다")
    void test_generate_six_numbers() {
        Lotto lotto = LottoGenerator.generate();
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @Test
    @DisplayName("생성된 로또 번호는 1부터 45 사이의 번호다")
    void test_generate_valid_range() {
        Lotto lotto = LottoGenerator.generate();
        List<Integer> numbers = lotto.getNumbers();
        assertThat(numbers).allMatch(n -> n >= 1 && n <= 45);
    }

    @Test
    @DisplayName("생성된 로또 번호는 중복이 없다")
    void test_generate_no_duplicates() {
        Lotto lotto = LottoGenerator.generate();
        List<Integer> numbers = lotto.getNumbers();
        assertThat(numbers).hasSize((int) numbers.stream().distinct().count());
    }

    @Test
    @DisplayName("생성된 로또 번호는 오름차순으로 정렬되어 있다")
    void test_generate_sorted() {
        Lotto lotto = LottoGenerator.generate();
        List<Integer> numbers = lotto.getNumbers();
        for (int i = 0; i < numbers.size() - 1; i++) {
            assertThat(numbers.get(i)).isLessThan(numbers.get(i + 1));
        }
    }
}