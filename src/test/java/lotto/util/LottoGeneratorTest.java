package lotto.util;

import org.junit.jupiter.api.RepeatedTest;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoGeneratorTest {
    @RepeatedTest(10)
    void generate_로또_번호는_6개이고_범위_내에서_중복없음() {
        List<Integer> numbers = LottoGenerator.generate();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
        assertThat(numbers).allMatch(n -> n >= 1 && n <= 45);
        assertThat(numbers).isSorted();
    }
}