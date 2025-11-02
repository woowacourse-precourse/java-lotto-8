package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("당첨 통계가 생성되고 모든 등수의 합이 로또 개수와 일치한다.")
    @Test
    void 당첨_통계가_생성되고_모든_등수의_합이_로또_개수와_일치한다() {
        Lottos lottos = new Lottos(5000);

        Lotto winningLotto = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);

        LottoResult result = new LottoResult(lottos, winning, 5000);

        int totalCount = result.getCount(Rank.FIRST)
                + result.getCount(Rank.SECOND)
                + result.getCount(Rank.THIRD)
                + result.getCount(Rank.FOURTH)
                + result.getCount(Rank.FIFTH)
                + result.getCount(Rank.NONE);

        assertThat(totalCount).isEqualTo(5);
    }

    @DisplayName("수익률이 0 이상의 값을 반환한다.")
    @Test
    void 수익률이_0_이상의_값을_반환한다() {
        Lottos lottos = new Lottos(3000);

        Lotto winningLotto = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);

        LottoResult result = new LottoResult(lottos, winning, 3000);

        assertThat(result.getProfitRate()).isGreaterThanOrEqualTo(0.0);
    }
}