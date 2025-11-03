package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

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

    @DisplayName("로또 머신은 지정한 개수만큼 로또를 발행한다.")
    @Test
    void 로또_머신은_지정한_개수만큼_로또를_발행한다() {
        List<Lotto> lottos = LottoMachine.generateLottos(5);
        assertThat(lottos).hasSize(5);
    }

    @DisplayName("결과 계산기가 로또와 당첨 번호의 일치 개수를 정확히 계산한다.")
    @Test
    void 결과_계산기가_일치_개수를_정확히_계산한다() {
        List<Integer> lottoNumbers = List.of(1, 2, 3, 10, 20, 30);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int matchCount = ResultCalculator.getMatchCount(lottoNumbers, winningNumbers);
        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("보너스 번호 일치 여부를 정확히 판별한다.")
    @Test
    void 보너스_번호_일치_여부_확인() {
        List<Integer> lottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        boolean hasBonus = ResultCalculator.hasBonus(lottoNumbers, 7);
        assertThat(hasBonus).isFalse();
    }
}
