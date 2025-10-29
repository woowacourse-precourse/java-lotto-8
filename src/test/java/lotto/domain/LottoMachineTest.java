package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    @DisplayName("구입 금액에 해당하는 개수만큼 로또를 발행한다")
    @Test
    void 로또_발행_개수_확인() {
        int purchaseAmount = 8000; // 8장
        List<Lotto> lottos = LottoMachine.generateLottos(purchaseAmount);

        assertThat(lottos).hasSize(8); // 8개 로또 생성 확인
    }

    @DisplayName("각 로또는 1~45 사이의 중복되지 않는 6개의 숫자로 구성된다")
    @Test
    void 로또_번호_유효성_검증() {
        int purchaseAmount = 1000;
        List<Lotto> lottos = LottoMachine.generateLottos(purchaseAmount);

        Lotto lotto = lottos.get(0);
        List<Integer> numbers = lotto.getNumbers();

        // 1. 6개인지 확인
        assertThat(numbers).hasSize(6);

        // 2. 중복 없는지 확인
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        assertThat(uniqueNumbers).hasSize(6);

        // 3. 모든 번호가 1~45 범위 내인지 확인
        assertThat(numbers).allMatch(num -> num >= 1 && num <= 45);
    }

    @DisplayName("로또 번호는 오름차순으로 정렬되어야 한다")
    @Test
    void 로또_번호_오름차순_정렬_확인() {
        int purchaseAmount = 1000;
        List<Lotto> lottos = LottoMachine.generateLottos(purchaseAmount);

        Lotto lotto = lottos.get(0);
        List<Integer> numbers = lotto.getNumbers();

        // 오름차순 여부 확인
        for (int i = 0; i < numbers.size() - 1; i++) {
            assertThat(numbers.get(i))
                    .isLessThanOrEqualTo(numbers.get(i + 1));
        }
    }
}
