package lotto.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

class LottoGeneratorTest {

    @Test
    void generate_ShouldReturnSixUniqueNumbersInRange() {
        List<Integer> numbers = LottoGenerator.generate();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
        assertThat(numbers).allMatch(num -> num >= 1 && num <= 45);
    }
}