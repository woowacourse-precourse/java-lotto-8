package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.util.List;
import lotto.exception.ExceptionMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoMachineTest {

    @Test
    void 당첨_번호와_보너스_번호가_중복되면_예외가_발생한다() {
        // given
        int duplicatedNumber = 1;
        Lotto winningLotto = new Lotto(List.of(duplicatedNumber, 2, 3, 4, 5, 6));
        int bonusNumber = duplicatedNumber;
        // when & then
        assertThatThrownBy(() -> new LottoMachine(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다(int bonusNumber) {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        // when & then
        assertThatThrownBy(() -> new LottoMachine(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.NUMBER_OUT_OF_RANGE.getMessage());
    }

    @Test
    void 로또를_추첨할_수_있다() {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 9;
        LottoMachine lottoMachine = new LottoMachine(winningLotto, bonusNumber);

        Lotto thirdRankLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        Lotto fifthRankLotto = new Lotto(List.of(1, 2, 3, 7, 8, 9));
        Lottos lottos = new Lottos(List.of(winningLotto, fifthRankLotto, thirdRankLotto));
        // when
        RankStatistics statistics = lottoMachine.draw(lottos);
        // then
        assertAll(
                () -> assertThat(statistics.getStatistics()).containsEntry(Rank.FIRST, 1),
                () -> assertThat(statistics.getStatistics()).containsEntry(Rank.SECOND, 0),
                () -> assertThat(statistics.getStatistics()).containsEntry(Rank.THIRD, 1),
                () -> assertThat(statistics.getStatistics()).containsEntry(Rank.FOURTH, 0),
                () -> assertThat(statistics.getStatistics()).containsEntry(Rank.FIFTH, 1)
        );
    }
}
