package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThat;

class LottoCheckerTest {

    @DisplayName("LottoChecker를 생성할 수 있다")
    @Test
    void LottoChecker를_생성할_수_있다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        assertThatCode(() -> new LottoChecker(winningLotto))
                .doesNotThrowAnyException();
    }

    @DisplayName("구매한 로또들과 당첨번호를 비교하여 MatchResult 리스트를 반환한다")
    @Test
    void 구매한_로또들과_당첨번호를_비교한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        LottoChecker checker = new LottoChecker(winningLotto);

        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7))
        );

        List<MatchResult> results = checker.checker(purchasedLottos);

        assertThat(results).hasSize(2);
        assertThat(results.get(0).getMatchCount()).isEqualTo(3);
        assertThat(results.get(0).isBonusMatch()).isFalse();
        assertThat(results.get(1).getMatchCount()).isEqualTo(5);
        assertThat(results.get(1).isBonusMatch()).isTrue();
    }

    @DisplayName("당첨 통계를 계산한다.")
    @Test
    void 당첨_통계를_계산한다() {
        // given
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winning, 7);
        LottoChecker checker = new LottoChecker(winningLotto);

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),  // 3개 = 5등
                new Lotto(List.of(1, 2, 3, 4, 11, 12)),   // 4개 = 4등
                new Lotto(List.of(1, 2, 3, 4, 5, 7))      // 5개+보너스 = 2등
        );

        // when
        LottoStatistics statistics = checker.calculateStatistics(lottos);

        // then
        assertThat(statistics.getCount(Prize.FIFTH)).isEqualTo(1);
        assertThat(statistics.getCount(Prize.FOURTH)).isEqualTo(1);
        assertThat(statistics.getCount(Prize.SECOND)).isEqualTo(1);
        assertThat(statistics.getCount(Prize.FIRST)).isEqualTo(0);
    }
}