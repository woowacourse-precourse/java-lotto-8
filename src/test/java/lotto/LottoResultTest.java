package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {
    @Test
    @DisplayName("당첨 번호와 6개 일치하면 1등")
    void first_rank_winning() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lotto, winningNumbers, bonusNumber);

        assertThat(result.getRank()).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("당첨 번호와 5개 일치하고 보너스 일치하면 2등")
    void second_rank_winning() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lotto, winningNumbers, bonusNumber);

        assertThat(result.getRank()).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("당첨 번호와 5개 일치하고 보너스 불일치하면 3등")
    void third_rank_winning() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lotto, winningNumbers, bonusNumber);

        assertThat(result.getRank()).isEqualTo(Rank.THIRD);
    }

    @Test
    @DisplayName("당첨 번호와 3개 일치하면 5등")
    void fifth_rank_winning() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lotto, winningNumbers, bonusNumber);

        assertThat(result.getRank()).isEqualTo(Rank.FIFTH);
    }

    @Test
    @DisplayName("당첨 번호와 2개 이하 일치하면 낙첨")
    void no_winning() {
        Lotto lotto = new Lotto(List.of(1, 2, 10, 11, 12, 13));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lotto, winningNumbers, bonusNumber);

        assertThat(result.getRank()).isEqualTo(Rank.NONE);
    }
}

