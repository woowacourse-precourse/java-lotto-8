package lotto;

import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import lotto.utils.LottoGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("Lotto 생성 시 번호가 오름차순으로 자동 정렬된다.")
    @Test
    void Lotto_생성_시_번호가_오름차순으로_자동_정렬된다() {
        List<Integer> unsortedNumbers = List.of(6, 5, 4, 3, 2, 1);
        Lotto lotto = new Lotto(unsortedNumbers);
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("구매한 로또들이 오름차순으로 정렬되어 있는지에 대한 테스트")
    @Test
    void 구매한_로또들이_오름차순으로_정렬되어_있지_않으면_예외가_발생한다() {
        int lottoCount = 5;

        List<Lotto> lottos = LottoGenerator.createLottos(lottoCount);

        for (Lotto lotto: lottos) {
            List<Integer> numbers = lotto.getNumbers();
            List<Integer> sorted = numbers.stream().sorted().toList();

            assertThat(numbers)
                    .as("로또 번호가 오름차순이어야 합니다." + numbers)
                    .isEqualTo(sorted);
        }
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void 보너스_번호가_1_45_범위를_벗어나면_예외가_발생한다(int invalidBonusNumber) {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, invalidBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int duplicateBonusNumber = 3; // 당첨 번호 중 하나

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, duplicateBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
    }
}
