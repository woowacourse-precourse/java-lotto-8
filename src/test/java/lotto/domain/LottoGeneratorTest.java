package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @DisplayName("구입 금액만큼 로또를 생성한다.")
    @Test
    void generateLottos_CountTest() {
        // given
        int purchaseAmount = 5000; // 5,000원 = 5장

        // when
        List<Lotto> lottos = LottoGenerator.generateLottos(purchaseAmount);

        // then
        assertThat(lottos).hasSize(5);
    }

    @DisplayName("생성된 로또 번호는 오름차순으로 정렬되어 있다.")
    @Test
    void generateLottos_SortTest() {
        // given
        int purchaseAmount = 1000; // 1장

        // when
        List<Lotto> lottos = LottoGenerator.generateLottos(purchaseAmount);
        List<Integer> numbers = lottos.get(0).getNumbers();

        // then
        assertThat(numbers).isSorted();
    }
}