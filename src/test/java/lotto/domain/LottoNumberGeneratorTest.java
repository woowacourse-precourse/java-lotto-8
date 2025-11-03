package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoNumberGeneratorTest {
    private static final int LOTTO_SIZE = 6;

    @Test
    void 생성된_로또_번호는_6개여야_한다() {
        LottoNumberGenerator generator = new LottoNumberGenerator();
        List<LottoNumber> generatedNumbers = generator.generate();
        int expected = LOTTO_SIZE;

        int actual = generatedNumbers.size();

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void 생성된_로또_번호는_오름차순으로_정렬되어있어야_한다() {
        LottoNumberGenerator generator = new LottoNumberGenerator();

        List<LottoNumber> generatedNumbers = generator.generate();

        assertThat(generatedNumbers).isSorted();
    }
}
