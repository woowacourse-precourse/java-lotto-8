package lotto.domain.generator;

import lotto.domain.RandomLottoNumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RandomLottoNumberGeneratorTest {
    private final RandomLottoNumberGenerator generator = new RandomLottoNumberGenerator();

    @DisplayName("랜덤 생성기는 1~45 범위의 중복 없는 6개 숫자를 오름차순으로 반환한다")
    @Test
    void generateNumbers() {
        List<Integer> numbers = generator.generate();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
        assertThat(numbers).isSorted();
        assertThat(numbers).allMatch(number -> number >= 1 && number <= 45);
    }
}

