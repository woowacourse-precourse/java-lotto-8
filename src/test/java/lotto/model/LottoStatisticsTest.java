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
}