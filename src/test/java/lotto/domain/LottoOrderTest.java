package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import lotto.domain.lotto.LottoOrder;
import lotto.domain.winning.WinningRank;
import lotto.domain.winning.WinningResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoOrderTest {
    private static final Integer BONUS_NUMBER = 10;
    private static final Integer LOTTO_PRICE = 1000;

    @DisplayName("구입 금액은 1000원으로 나누어 떨어지지 않으면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {1001, 3003, 9009, 102001})
    void 구입_금액_1000원으로_나누어_떨어지지_않으면_예외(Integer purchaseAmount) {
        assertThatThrownBy(() -> createOrderWithMockNumberPicker(purchaseAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1000원으로 나누어 떨어져야 합니다.");
    }

    @DisplayName("구입 금액이 1000원으로 나누어 떨어지면 구입이 가능하다")
    @ParameterizedTest
    @ValueSource(ints = {1000, 3000, 9000, 102000})
    void 구입_금액_1000원_나누어_떨어지면_구입_가능(Integer purchaseAmount) {
        assertThatNoException()
                .isThrownBy(() -> createOrderWithMockNumberPicker(purchaseAmount));
    }

    private LottoOrder createOrderWithMockNumberPicker(Integer purchaseAmount) {
        return new LottoOrder(purchaseAmount,
                (start, end, count) -> List.of(1, 2, 3, 4, 5, 6));
    }

    @DisplayName("구매한 로또들에 대한 당첨 결과를 확인할 수 있다")
    @Test
    void 구매한_로또들_당첨_결과_확인() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        List<List<Integer>> generatedNumbers = List.of(
                List.of(1, 2, 3, 4, 5, 6),              // 1등
                List.of(1, 2, 3, 4, 5, BONUS_NUMBER),   // 2등
                List.of(1, 2, 3, 4, 5, 11),             // 3등
                List.of(1, 2, 3, 4, 5, 11),             // 3등 (2개)
                List.of(1, 2, 3, 4, 11, 12),            // 4등
                List.of(1, 2, 3, 11, 12, 13),           // 5등
                List.of(11, 12, 13, 14, 15, 16)         // 꽝
        );
        Integer purchaseAmount = generatedNumbers.size() * LOTTO_PRICE;
        LottoOrder lottoOrder = new LottoOrder(purchaseAmount, new MockNumberPicker(generatedNumbers));

        WinningResult winningResult = lottoOrder.getWinningResult(winningNumbers, BONUS_NUMBER);

        assertThat(winningResult.toString()).contains(
                "3개 일치 (5,000원) - 1개",
                "4개 일치 (50,000원) - 1개",
                "5개 일치 (1,500,000원) - 2개",
                "5개 일치, 보너스 볼 일치 (30,000,000원) - 1개",
                "6개 일치 (2,000,000,000원) - 1개",
                "총 수익률은 " + expectedRateOfReturn(purchaseAmount) + "%입니다."
        );
    }

    private String expectedRateOfReturn(Integer purchaseAmount) {
        double expectedRateOfReturn = expectedTotalPrizeMoney().doubleValue() / purchaseAmount * 100;
        DecimalFormat rateFormatter = new DecimalFormat("###.#");
        return rateFormatter.format(expectedRateOfReturn); // 29043642.857... 에서 소수점 둘째 자리에서 반올림
    }

    private Long expectedTotalPrizeMoney() {
        Map<WinningRank, Long> expectedResult = Map.of(
                WinningRank.FIRST, 1L,
                WinningRank.SECOND, 1L,
                WinningRank.THIRD, 2L, // 3등은 2개
                WinningRank.FORTH, 1L,
                WinningRank.FIFTH, 1L,
                WinningRank.NONE, 1L
        );

        return expectedResult.keySet().stream()
                .mapToLong(rank -> rank.getPrizeMoney() * expectedResult.get(rank))
                .sum();
    }
}
