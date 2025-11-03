package lotto;

import java.util.Map;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

    @Test
    void 범위가_1부터_45가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 서로_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_받은_금액만큼_로또를_생성한다() {
        // given
        long amount = 5000L;

        // when
        List<Lotto> lottos = Lotto.createLottosByInputAmount(amount);

        // then
        assertThat(lottos.size()).isEqualTo(5);
    }

    @Test
    void 로또_등수를_계산한다() {
        // given

        WinningNumbers winningNumbers = new WinningNumbers(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                7
        );

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),   // 6개 일치 → 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),   // 5개 + 보너스(7) → 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),   // 5개 일치 → 3등
                new Lotto(List.of(1, 2, 3, 4, 9, 10)),  // 4개 일치 → 4등
                new Lotto(List.of(1, 2, 3, 11, 12, 13)), // 3개 일치 → 5등
                new Lotto(List.of(1, 2, 11, 12, 13, 14)), // 2개 일치 → 미당첨
                new Lotto(List.of(1, 11, 12, 13, 14, 15)), // 1개 일치 → 미당첨
                new Lotto(List.of(11, 12, 13, 14, 15, 16)) // 0개 일치 → 미당첨
        );

        // when
        Map<Rank, Integer> results = Lotto.summarizeResults(winningNumbers, lottos);

        // then
        assertThat(results.get(Rank.FIRST)).isEqualTo(1);  // 1등 1개
        assertThat(results.get(Rank.SECOND)).isEqualTo(1); // 2등 1개
        assertThat(results.get(Rank.THIRD)).isEqualTo(1);  // 3등 1개
        assertThat(results.get(Rank.FOURTH)).isEqualTo(1); // 4등 1개
        assertThat(results.get(Rank.FIFTH)).isEqualTo(1);  // 5등 1개
        assertThat(results.get(Rank.MISS)).isEqualTo(3);   // 미당첨 3개
    }

}
