package lotto.domain;

import lotto.common.LottoRank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


class LottoResultCalculatorTest {
    private LottoResultCalculator lottoResultCalculator;
    private final List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
    private final int bonusNumber = 7;

    @BeforeEach
    void setUp() {
        lottoResultCalculator = new LottoResultCalculator(winningNumbers, bonusNumber);
    }
    @Test
    void 로또_결과_통계_반환테스트(){
        List<Lotto> lottos = List.of(
                new Lotto(winningNumbers),
                new Lotto(List.of(1,2,3,4,5,bonusNumber)),
                new Lotto(List.of(1,2,3,4,5,16)),
                new Lotto(List.of(1,2,3,4,15,16)),
                new Lotto(List.of(1,2,3,14,15,16))
                );
        Map<LottoRank, Integer> actual = lottoResultCalculator.calculateStatistics(lottos);
        assertThat(actual.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(actual.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(actual.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(actual.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(actual.get(LottoRank.FIFTH)).isEqualTo(1);
    }

    @Test
    void 당첨내역_없는_LottoRank에_접근시_0반환(){
        List<Lotto> lottos = List.of(
                new Lotto(winningNumbers)
        );
        Map<LottoRank, Integer> actual = lottoResultCalculator.calculateStatistics(lottos);
        assertThat(actual.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(actual.get(LottoRank.SECOND)).isEqualTo(0);
        assertThat(actual.get(LottoRank.THIRD)).isEqualTo(0);
        assertThat(actual.get(LottoRank.FOURTH)).isEqualTo(0);
        assertThat(actual.get(LottoRank.FIFTH)).isEqualTo(0);
    }

    @Test
    void 모두꽝인경우_테스트(){
        List<Integer> missingNumbers = List.of(11, 12, 13, 14, 15, 16);
        int lottoCount = 10;
        List<Lotto> lottos = new ArrayList<>();
        for(int i=0; i<lottoCount; i++){
            lottos.add(new Lotto(missingNumbers));
        }

        Map<LottoRank, Integer> actual = lottoResultCalculator.calculateStatistics(lottos);
        assertThat(actual.get(LottoRank.MISS)).isEqualTo(10);
    }


    @Test
    void 모두꽝인경우_수익률이0(){
        Map<LottoRank, Integer> statistics = Map.of(
                LottoRank.FIRST, 0,
                LottoRank.SECOND, 0,
                LottoRank.THIRD, 0,
                LottoRank.FOURTH, 0,
                LottoRank.FIFTH, 0,
                LottoRank.MISS, 10
        );

        double actual = lottoResultCalculator.calculateProfitRate(statistics, 10000);
        assertThat(actual).isEqualTo(0.0);
    }

    @Test
    void 당첨금이있는경우_수익률계산(){
        Map<LottoRank, Integer> statistics = Map.of(
                LottoRank.FIFTH, 2,
                LottoRank.MISS, 8
        );

        double actual = lottoResultCalculator.calculateProfitRate(statistics, 10000);
        assertThat(actual).isEqualTo(100.0);
    }
}
