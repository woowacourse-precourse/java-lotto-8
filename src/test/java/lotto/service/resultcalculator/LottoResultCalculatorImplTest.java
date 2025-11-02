package lotto.service.resultcalculator;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoResultCalculatorImplTest {

    private LottoResultCalculatorImpl calculator = new LottoResultCalculatorImpl();

    @Test
    void 통합_계산시_순위별_개수와_수익률이_모두_올바르게_계산되어야_한다() {
        //given
        List<Lotto> sampleLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 10, 11, 12, 13)),
                new Lotto(List.of(1, 10, 11, 12, 13, 14)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        double expectReturnOfInvestment = 33358416.7;

        //when
        LottoResult gameResult = calculator.calculate(sampleLottos, winningNumbers, bonusNumber);

        //then
        Map<LottoRank, Integer> rankingCounts = gameResult.rankingCounts();
        Assertions.assertEquals(1, rankingCounts.get(LottoRank.FIRST), "1등 개수 오류");
        Assertions.assertEquals(1, rankingCounts.get(LottoRank.THIRD), "3등 개수 오류");
        Assertions.assertEquals(1, rankingCounts.get(LottoRank.FIFTH), "5등 개수 오류");
        Assertions.assertEquals(3, rankingCounts.get(LottoRank.MISS), "낙첨 개수 오류");

        Assertions.assertEquals(expectReturnOfInvestment, gameResult.rateOfReturn(), 0.1, "총 수익률 계산 및 반올림 오류");
    }

    @ParameterizedTest
    @MethodSource("test_data")
    void 구매_로또가_다양할때_순위별_개수를_정확히_집계해야_한다(
            List<Lotto> sampleLottos,
            List<Integer> winningNumbers,
            int bonusNumber,
            Map<LottoRank, Integer> expectedRankingCount
    ) {
        LottoResult gameResult = calculator.calculate(sampleLottos, winningNumbers, bonusNumber);

        Map<LottoRank, Integer> realRankingCount = gameResult.rankingCounts();

        for (LottoRank rank : LottoRank.values()) {
            int expectCount = expectedRankingCount.getOrDefault(rank, 0);

            Assertions.assertEquals(expectCount, realRankingCount.get(rank));
        }
    }

    static Stream<Arguments> test_data() {
        return Stream.of(
                Arguments.of(List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6))),
                        List.of(1, 2, 3, 4, 5, 6), 7,
                        Map.of(LottoRank.FIRST, 1)),

                Arguments.of(List.of(new Lotto(List.of(1, 2, 3, 4, 5, 7))),
                        List.of(1, 2, 3, 4, 5, 6), 7,
                        Map.of(LottoRank.SECOND, 1)),

                Arguments.of(List.of(
                                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                                new Lotto(List.of(10, 11, 12, 13, 14, 15))
                        ),
                        List.of(1, 2, 3, 4, 5, 6), 7,
                        Map.of(LottoRank.THIRD, 1, LottoRank.FIFTH, 1, LottoRank.MISS, 1))
        );
    }
}