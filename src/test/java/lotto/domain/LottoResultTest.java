package lotto.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LottoResultTest {

    static Stream<Arguments> resultsAndRateProvide() {
        return Stream.of(
                Arguments.of(List.of(Rank.FIFTH, Rank.LOSE, Rank.LOSE, Rank.LOSE), 100.0),
                Arguments.of(List.of(Rank.FIFTH, Rank.FIFTH, Rank.LOSE, Rank.LOSE), 200.0)
        );
    }

    @DisplayName("당첨 내역을 받아 수익률 출력하기")
    @ParameterizedTest
    @MethodSource("resultsAndRateProvide")
    void 당첨_내역을_받아_수익률_출력하기(List<Rank> ranks, double expected) {
        Money money = new Money(5000);
        LottoResult lottoResult = new LottoResult(ranks, money);

        assertEquals(expected, lottoResult.calculateRateOfReturn());
    }
}
