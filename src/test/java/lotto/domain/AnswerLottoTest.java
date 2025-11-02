package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class AnswerLottoTest {

    @Test
    void 보너스_번호가_1_45_범위를_벗어나면_예외_발생() {
        Lotto answerNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new AnswerLotto(answerNumbers, 46))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new AnswerLotto(answerNumbers, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외_발생() {
        Lotto answerNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new AnswerLotto(answerNumbers, 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 사용자_로또를_받아_등수를_계산() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        AnswerLotto answerLotto = new AnswerLotto(lotto, 7);

        Lotto userLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        Rank rank = answerLotto.calculateRank(userLotto);
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }
}
