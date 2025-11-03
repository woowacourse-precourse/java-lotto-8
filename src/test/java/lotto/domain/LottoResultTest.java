package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoResultTest {
    private static final long SUM_ALL_PRIZE_MONEY = 5000 + 50000 + 30000000 + 2000000000;
    private static final long BUY_MONEY = 4000;

    @Test
    void 맞은_개수에_해당하는_상금을_전부_더하여_반환해야_한다() {
        List<LottoRank> ranks = new ArrayList<>();
        ranks.add(LottoRank.FIFTH_PRIZE);
        ranks.add(LottoRank.FOURTH_PRIZE);
        ranks.add(LottoRank.SECOND_PRIZE);
        ranks.add(LottoRank.FIRST_PRIZE);
        LottoResult lottoResult = LottoResult.of(ranks);

        long totalPrize = lottoResult.totalPrize();

        assertThat(totalPrize).isEqualTo(SUM_ALL_PRIZE_MONEY);
    }

    @Test
    void 맞은_숫자_개수에_해당하는_로또의_개수를_세어_반환해야_한다() {
        List<LottoRank> ranks = new ArrayList<>();
        ranks.add(LottoRank.FOURTH_PRIZE);
        ranks.add(LottoRank.FOURTH_PRIZE);
        ranks.add(LottoRank.SECOND_PRIZE);
        ranks.add(LottoRank.FIRST_PRIZE);

        LottoResult lottoResult = LottoResult.of(ranks);

        assertSoftly(soft -> {
            soft.assertThat(lottoResult.countRank(LottoRank.FOURTH_PRIZE)).isEqualTo(2);
            soft.assertThat(lottoResult.countRank(LottoRank.SECOND_PRIZE)).isEqualTo(1);
            soft.assertThat(lottoResult.countRank(LottoRank.FIRST_PRIZE)).isEqualTo(1);
        });
    }

    @Test
    void 구매_금액을_받아_수익률을_반환한다() {
        List<LottoRank> ranks = new ArrayList<>();
        ranks.add(LottoRank.FIFTH_PRIZE);
        ranks.add(LottoRank.FOURTH_PRIZE);
        ranks.add(LottoRank.SECOND_PRIZE);
        ranks.add(LottoRank.FIRST_PRIZE);
        LottoResult lottoResult = LottoResult.of(ranks);

        double profitRate = lottoResult.profitRate(Money.from(BUY_MONEY));

        assertThat(profitRate).isEqualTo((double)SUM_ALL_PRIZE_MONEY / (double)BUY_MONEY * 100);
    }

    @Test
    void Lottos와_당첨_번호를_평가하여_올바른_LottoResult를_생성한다() {
        Lotto winningNumbers = Lotto.of(List.of(
                LottoNumber.from("1"),
                LottoNumber.from("2"),
                LottoNumber.from("3"),
                LottoNumber.from("4"),
                LottoNumber.from("5"),
                LottoNumber.from("6")
        ));
        LottoNumber bonusNumber = LottoNumber.from("7");

        Lotto lotto1 = Lotto.of(List.of(
                LottoNumber.from("1"),
                LottoNumber.from("2"),
                LottoNumber.from("3"),
                LottoNumber.from("10"),
                LottoNumber.from("11"),
                LottoNumber.from("12")
        ));
        Lotto lotto2 = Lotto.of(List.of(
                LottoNumber.from("1"),
                LottoNumber.from("2"),
                LottoNumber.from("3"),
                LottoNumber.from("4"),
                LottoNumber.from("11"),
                LottoNumber.from("12")
        ));
        Lotto lotto3 = Lotto.of(List.of(
                LottoNumber.from("1"),
                LottoNumber.from("2"),
                LottoNumber.from("13"),
                LottoNumber.from("14"),
                LottoNumber.from("15"),
                LottoNumber.from("16")
        ));

        Lottos lottos = Lottos.of(List.of(lotto1, lotto2, lotto3));

        LottoResult lottoResult = LottoResult.evaluate(lottos, winningNumbers, bonusNumber);

        assertSoftly(soft -> {
            soft.assertThat(lottoResult.countRank(LottoRank.FIFTH_PRIZE)).isEqualTo(1);
            soft.assertThat(lottoResult.countRank(LottoRank.FOURTH_PRIZE)).isEqualTo(1);
            soft.assertThat(lottoResult.countRank(LottoRank.NO_PRIZE)).isEqualTo(1);
            soft.assertThat(lottoResult.countRank(LottoRank.FIRST_PRIZE)).isEqualTo(0);
        });
    }
}
