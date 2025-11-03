package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("6개 일치하면 1등")
    @Test
    void calculateFirstRank() {
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 6));
        LottoWinningNumbers winningNumbers = LottoWinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);

        Rank rank = LottoResult.calculateRank(lotto, winningNumbers);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스 번호 일치하면 2등")
    @Test
    void calculateSecondRank() {
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 7));
        LottoWinningNumbers winningNumbers = LottoWinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);

        Rank rank = LottoResult.calculateRank(lotto, winningNumbers);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하고 보너스 번호 불일치하면 3등")
    @Test
    void calculateThirdRank() {
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 8));
        LottoWinningNumbers winningNumbers = LottoWinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);

        Rank rank = LottoResult.calculateRank(lotto, winningNumbers);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("2개 이하 일치하면 낙첨으로 꽝")
    @Test
    void calculateNoneRank() {
        Lotto lotto = Lotto.from(List.of(1, 2, 8, 9, 10, 11));
        LottoWinningNumbers winningNumbers = LottoWinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);

        Rank rank = LottoResult.calculateRank(lotto, winningNumbers);

        assertThat(rank).isEqualTo(Rank.NONE);
    }
}