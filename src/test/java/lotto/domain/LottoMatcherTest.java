package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMatcherTest {

    @Test
    @DisplayName("6개 모두 일치하면 1등으로 판정한다")
    void 여섯개_모두_일치하면_1등으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등으로 판정한다")
    void 다섯개_일치하고_보너스_번호가_일치하면_2등으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 7)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 번호가 불일치하면 3등으로 판정한다")
    void 다섯개_일치하고_보너스_번호가_불일치하면_3등으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 8)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("4개 일치하면 4등으로 판정한다")
    void 네개_일치하면_4등으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 8, 9)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FOURTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("3개 일치하면 5등으로 판정한다")
    void 세개_일치하면_5등으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 8, 9, 10)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("2개 이하 일치하면 낙첨으로 판정한다")
    void 두개_이하_일치하면_낙첨으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 8, 9, 10, 11)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.NONE)).isEqualTo(1);
    }

    @Test
    @DisplayName("하나도 일치하지 않으면 낙첨으로 판정한다")
    void 하나도_일치하지_않으면_낙첨으로_판정한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(8, 9, 10, 11, 12, 13)));
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.NONE)).isEqualTo(1);
    }

    @Test
    @DisplayName("여러 장의 로또를 한 번에 판정할 수 있다")
    void 여러_장의_로또를_한_번에_판정할_수_있다() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),  // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10))  // 5등
        );
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(result.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("같은 등수가 여러 개 있으면 개수를 누적한다")
    void 같은_등수가_여러_개_있으면_개수를_누적한다() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),  // 5등
                new Lotto(List.of(1, 2, 3, 11, 12, 13)), // 5등
                new Lotto(List.of(1, 2, 3, 14, 15, 16))  // 5등
        );
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(3);
    }

    @Test
    @DisplayName("모두 낙첨이면 NONE의 개수만 증가한다")
    void 모두_낙첨이면_NONE의_개수만_증가한다() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15)),
                new Lotto(List.of(20, 21, 22, 23, 24, 25)),
                new Lotto(List.of(30, 31, 32, 33, 34, 35))
        );
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.NONE)).isEqualTo(3);
        assertThat(result.get(LottoRank.FIRST)).isNull();
        assertThat(result.get(LottoRank.SECOND)).isNull();
        assertThat(result.get(LottoRank.THIRD)).isNull();
        assertThat(result.get(LottoRank.FOURTH)).isNull();
        assertThat(result.get(LottoRank.FIFTH)).isNull();
    }

    @Test
    @DisplayName("빈 로또 리스트를 전달하면 빈 결과를 반환한다")
    void 빈_로또_리스트를_전달하면_빈_결과를_반환한다() {
        // given
        List<Lotto> lottos = List.of();
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("당첨 번호와 순서가 달라도 일치 개수를 정확히 계산한다")
    void 당첨_번호와_순서가_달라도_일치_개수를_정확히_계산한다() {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(6, 5, 4, 3, 2, 1))); // 순서만 반대
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 일치 시 보너스 번호 매칭 여부를 정확히 구분한다")
    void 다섯개_일치_시_보너스_번호_매칭_여부를_정확히_구분한다() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 5개 일치 + 보너스 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 8))   // 5개 일치 + 보너스 불일치
        );
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("대량의 로또도 정확히 판정할 수 있다")
    void 대량의_로또도_정확히_판정할_수_있다() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등 x1
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),  // 4등 x1
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4등 x1
                new Lotto(List.of(1, 2, 3, 4, 12, 13)), // 4등 x1
                new Lotto(List.of(20, 21, 22, 23, 24, 25)) // 낙첨 x1
        );
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        HashMap<LottoRank, Integer> result = LottoMatcher.match(lottos, winningLotto);

        // then
        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.get(LottoRank.FOURTH)).isEqualTo(3);
        assertThat(result.get(LottoRank.NONE)).isEqualTo(1);
    }
}
