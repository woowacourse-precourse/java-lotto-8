package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoStatisticTest {

    private final SpecifiedNumber specifiedNumber = new SpecifiedNumber(List.of(1, 2, 3, 4, 5, 6));
    private final LottoSystem lottoSystem = new LottoSystem(specifiedNumber);
    private final Validator validator = new Validator();

    List<Lotto> lotto = lottoSystem.createLotto(1);

    private final LottoStatistic lottoStatistic = new LottoStatistic(lotto);


    @DisplayName("로또 번호 6개가 맞는지 테스트")
    @Test
    void isCorrectNumberSix() {
        //given
        List<Integer> winningNumber = validator.winningNumber("1,2,3,4,5,6");
        String inputBonus = "7";
        int bonusNumber = validator.bonusNumber(winningNumber, inputBonus);

        //when
        Map<Rank, Integer> statistic = lottoStatistic.findRank(winningNumber, bonusNumber);

        //then
        assertThat(statistic.get(Rank.MATCH_SIX)).isEqualTo(1);
    }

    @DisplayName("로또 번호 5개와 보너스 번호가 맞는지 테스트")
    @Test
    void isCorrectNumberFiveAndBonus() {
        //given
        List<Integer> winningNumber = validator.winningNumber("1,2,3,4,5,10");
        String inputBonus = "6";
        int bonusNumber = validator.bonusNumber(winningNumber, inputBonus);

        //when
        Map<Rank, Integer> statistic = lottoStatistic.findRank(winningNumber, bonusNumber);

        //then
        assertThat(statistic.get(Rank.MATCH_FIVE_AND_BONUS)).isEqualTo(1);
    }

    @DisplayName("로또 번호 5개가 맞는지 테스트")
    @Test
    void isCorrectNumberFive() {
        //given
        List<Integer> winningNumber = validator.winningNumber("1,2,3,4,5,10");
        String inputBonus = "7";
        int bonusNumber = validator.bonusNumber(winningNumber, inputBonus);

        //when
        Map<Rank, Integer> statistic = lottoStatistic.findRank(winningNumber, bonusNumber);

        //then
        assertThat(statistic.get(Rank.MATCH_FIVE)).isEqualTo(1);
    }

    @DisplayName("로또 번호 4개가 맞는지 테스트")
    @Test
    void isCorrectNumberFour() {
        //given
        List<Integer> winningNumber = validator.winningNumber("1,2,3,4,10,11");
        String inputBonus = "7";
        int bonusNumber = validator.bonusNumber(winningNumber, inputBonus);

        //when
        Map<Rank, Integer> statistic = lottoStatistic.findRank(winningNumber, bonusNumber);

        //then
        assertThat(statistic.get(Rank.MATCH_FOUR)).isEqualTo(1);
    }

    @DisplayName("로또 번호 3개가 맞는지 테스트")
    @Test
    void isCorrectNumberThree() {
        //given
        List<Integer> winningNumber = validator.winningNumber("1,2,3,10,11,12");
        String inputBonus = "7";
        int bonusNumber = validator.bonusNumber(winningNumber, inputBonus);

        //when
        Map<Rank, Integer> statistic = lottoStatistic.findRank(winningNumber, bonusNumber);

        //then
        assertThat(statistic.get(Rank.MATCH_THREE)).isEqualTo(1);
    }

    @DisplayName("총 수익률이 올바르게 계산되는지 테스트")
    @Test
    void isCorrectTotalPrizeRate() {
        //given
        Map<Rank, Integer> statisticRank = new HashMap<>();
        statisticRank.put(Rank.MATCH_SIX, 1);
        int purchaseAmount = 8000;

        //when
        double prizeRate = lottoStatistic.totalPrizeRate(statisticRank, purchaseAmount);

        //then
        assertThat(prizeRate).isEqualTo(25_000_000);
    }
}
