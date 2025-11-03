package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {
    @Test
    void 로또를_생성한다() {
        Lotto lotto = LottoGenerator.generate();

        assertThat(lotto.getNumbers()).hasSize(6);
        assertThat(lotto.getNumbers())
                .allMatch(number -> number >= Lotto.MIN_NUMBER && number <= Lotto.MAX_NUMBER);
    }

    @Test
    void 생성된_로또_번호는_오름차순으로_정렬되어_있다() {
        Lotto lotto = LottoGenerator.generate();

        List<Integer> numbers = lotto.getNumbers();
        for (int i = 0; i < numbers.size() - 1; i++) {
            assertThat(numbers.get(i)).isLessThan(numbers.get(i + 1));
        }
    }

    @Test
    void 여러_장의_로또를_생성한다() {
        int count = 5;
        List<Lotto> lottos = LottoGenerator.generateMultiple(count);

        assertThat(lottos).hasSize(count);
        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers()).hasSize(6);
        }
    }

    @Test
    void 생성된_로또의_번호가_중복되지_않는다() {
        Lotto lotto = LottoGenerator.generate();

        List<Integer> numbers = lotto.getNumbers();
        long uniqueCount = numbers.stream().distinct().count();
        assertThat(uniqueCount).isEqualTo(6);
    }
}

