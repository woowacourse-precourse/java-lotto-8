package lotto.domain.generator;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RandomLottoGeneratorTest {

    @Test
    @DisplayName("랜덤 생성은 6개 유일/범위 내 숫자를 가진 Lotto를 반환")
    void generate_ok() {
        Lotto lotto = RandomLottoGenerator.generate();
        assertThat(lotto.getNumbers()).hasSize(6);
        assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
        assertThat(lotto.getNumbers()).allMatch(n -> n >= 1 && n <= 45);
        assertThat(lotto.getNumbers()).isSorted();
    }

    @RepeatedTest(3)
    @DisplayName("여러 번 생성해도 항상 유효")
    void generate_many() {
        Lotto lotto = RandomLottoGenerator.generate();
        assertThat(lotto.getNumbers()).hasSize(6);
        assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
        assertThat(lotto.getNumbers()).allMatch(n -> n >= 1 && n <= 45);
    }
}