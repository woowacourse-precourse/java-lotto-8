package lotto.model;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class LottoStatisticsTest {
    @DisplayName("3개 일치하면 3개 일치 rank의 로또의 개수 +1")
    @Test
    void 당첨로또와_3개_일치하면_해당_rank의_로또개수_더하기1(){
        LottoStatistics lottoStatistics = new LottoStatistics();
        //Rank,Lotto,WinningLotto
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto winningNumbers = new Lotto(List.of(22,21,6,33,2,1));
        WinningLotto winningLotto = new WinningLotto(winningNumbers,15);
        Rank rankNum =winningLotto.match(lotto); //FIFTH
        lottoStatistics.add(rankNum); //count+1
        assertThat(lottoStatistics.getCount(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("10장 구매했을 때 5등 2개, 4등 1개, 3등 1개 있으면 수익률은 15600%이다")
    @Test
    void 구매장수가_10장일때_5등2개_4등1개_3등_1개면_수익률은_15600이다(){
        LottoStatistics lottoStatistics = new LottoStatistics();
        lottoStatistics.add(Rank.FIFTH);
        lottoStatistics.add(Rank.FIFTH);
        lottoStatistics.add(Rank.FOURTH);
        lottoStatistics.add(Rank.THIRD);

        double revenueRate = lottoStatistics.calculate(lottoStatistics, 10000);//10000원은 purchaseAmount
        assertThat(revenueRate).isEqualTo(15600);

    }
}