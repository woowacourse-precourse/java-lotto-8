package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @Test
    @DisplayName("로또 번호 6개를 자동으로 생성한다")
    void generate() {
        LottoGenerator generator = new LottoGenerator();
        Lotto lotto = generator.generate();

        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @Test
    @DisplayName("생성된 로또 번호는 1부터 45 사이의 숫자다")
    void generateValidRange() {
        LottoGenerator generator = new LottoGenerator();
        Lotto lotto = generator.generate();

        assertThat(lotto.getNumbers()).allMatch(number -> number >= 1 && number <= 45);
    }

    @Test
    @DisplayName("생성된 로또 번호는 중복되지 않는다")
    void generateUniqueNumbers() {
        LottoGenerator generator = new LottoGenerator();
        Lotto lotto = generator.generate();

        assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("여러 번 생성해도 유효한 로또가 생성된다")
    void generateMultipleTimes() {
        LottoGenerator generator = new LottoGenerator();

        for (int i = 0; i < 10; i++) {
            Lotto lotto = generator.generate();
            assertThat(lotto.getNumbers()).hasSize(6);
            assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
        }
    }
}
