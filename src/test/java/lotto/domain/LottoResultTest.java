package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {
    @Test
    void 로또_결과를_생성할_수_있다() {
        List<Rank> ranks = List.of(Rank.FIRST);
        int purchaseAmount = 1000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);

        assertThat(lottoResult).isNotNull();
    }

    @Test
    void 수익률을_계산할_수_있다() {
        List<Rank> ranks = List.of(Rank.FIFTH);
        int purchaseAmount = 1000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        assertThat(lottoResult.getInterestRate()).isEqualTo(500.0);
    }

    @Test
    void 수익률_계산_4등_1개() {
        List<Rank> ranks = List.of(Rank.FOURTH);
        int purchaseAmount = 1000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        assertThat(lottoResult.getInterestRate()).isEqualTo(5000.0);
    }

    @Test
    void 수익률_계산_3등_1개() {
        List<Rank> ranks = List.of(Rank.THIRD);
        int purchaseAmount = 1000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        assertThat(lottoResult.getInterestRate()).isEqualTo(150000.0);
    }

    @Test
    void 수익률_계산_2등_1개() {
        List<Rank> ranks = List.of(Rank.SECOND);
        int purchaseAmount = 1000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        assertThat(lottoResult.getInterestRate()).isEqualTo(3000000.0);
    }

    @Test
    void 수익률_계산_1등_1개() {
        List<Rank> ranks = List.of(Rank.FIRST);
        int purchaseAmount = 1000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        assertThat(lottoResult.getInterestRate()).isEqualTo(200000000.0);
    }

    @Test
    void 모두_낙첨일_때_수익률은_0이다() {
        List<Rank> ranks = List.of(Rank.MISS, Rank.MISS, Rank.MISS);
        int purchaseAmount = 3000;

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        assertThat(lottoResult.getInterestRate()).isEqualTo(0.0);
    }
}
