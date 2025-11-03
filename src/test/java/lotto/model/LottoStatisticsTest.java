package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoStatisticsTest {

    @ParameterizedTest
    @CsvSource({
            "'1,2,3,4,5,6', 7, 200_000_000",
            "'1,2,3,4,5,45', 6, 3_000_000",
            "'1,2,3,4,5,45', 7, 150_000",
            "'1,2,3,43,44,45', 7, 500",
            "'1,2,42,43,44,45', 7, 0",
            "'1,41,42,43,44,45', 7, 0",
            "'40,41,42,43,44,45', 7, 0"
    })
    void 수익률_계산_테스트(String prizeNumbersString, int bonusNumber, double profitRate) {
        // given
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6))); // 계산 편의를 위해 로또는 하나만
        List<Integer> prizes = Arrays.stream(prizeNumbersString.split(","))
                .map(Integer::parseInt)
                .toList();

        PrizeNumbers prizeNumbers = new PrizeNumbers(prizes);
        prizeNumbers.addBonusNumber(bonusNumber);
        LottoStatistics statistics = new LottoStatistics(lottos, prizeNumbers);

        // when
        statistics.calculate();
        double calculatedProfitRate = statistics.getTotalProfitRate();

        // then
        assertThat(calculatedProfitRate).isEqualTo(profitRate);
    }
}
