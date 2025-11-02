package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("로또 번호 생성기 (LottoGenerator)")
class LottoGeneratorTest {

    @Test
    @DisplayName("랜덤 로또 번호를 생성하면, 1~45 사이의 중복 없는 6개 숫자를 반환한다")
    void shouldGenerateSixUniqueNumbersBetweenOneAndFortyFive() {
        // Given
        LottoGenerator generator = new LottoGenerator();

        // When
        Lotto lotto = generator.generate();

        // Then
        assertThat(lotto.getNumbers())
                .as("로또 번호는 6개여야 한다")
                .hasSize(6)
                .as("모든 번호는 1~45 범위여야 한다")
                .allMatch(num -> num >= 1 && num <= 45)
                .as("중복된 번호가 없어야 한다")
                .doesNotHaveDuplicates()
                .as("오름차순으로 정렬되어야 한다")
                .isSorted();
    }
}
