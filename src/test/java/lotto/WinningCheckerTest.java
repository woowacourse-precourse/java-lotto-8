package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class WinningCheckerTest {

    @Test
    void 번호가_6개_일치하면_1등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("1");

    }

    @Test
    void 번호가_5개_일치하고_보너스_번호가_있으면_2등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,7));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("2");
    }

    @Test
    void 번호가_5개_일치하면_3등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,8));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("3");
    }

    @Test
    void 번호가_4개_일치하면_4등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,8,9));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("4");
    }

    @Test
    void 번호가_3개_일치하면_5등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,8,9,10));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("5");
    }

    @Test
    void 번호가_2개_이하면_꽝을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,8,9,10,11));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("꽝");
    }
}
