package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ResultTest {

    @Test
    @DisplayName("당첨 결과 계산 및 수익률")
    void 당첨_결과_및_수익률_계산() {
        Lotto winningNumbers = new Lotto(List.of(1,2,3,4,5,6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lottos purchased = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(1,2,3,4,5,7)),
                new Lotto(List.of(1,2,3,4,5,8))
        ));

        Result result = new Result(purchased, winningLotto);

        assertThat(result.getResultMap().get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.getResultMap().get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.getResultMap().get(LottoRank.THIRD)).isEqualTo(1);

        double profitRate = result.calculateProfitRate(3000);
        assertThat(profitRate).isGreaterThan(0);
    }
}
