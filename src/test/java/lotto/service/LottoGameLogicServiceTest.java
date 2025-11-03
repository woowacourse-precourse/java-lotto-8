package lotto.service;


import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import lotto.domain.BonusNumber;
import lotto.dto.GameResultDto;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.EnumMap;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.within;

public class LottoGameLogicServiceTest {
    private static final long PURCHASE_AMOUNT_ZERO = 0L;
    private static final long ANY_TOTAL_REWARD = 1_000_000L;
    private static final long ZERO_REWARD = 0L;
    private static final long MINIMUM_REWARD = 0L;
    private static final double ZERO_YIELD = 0.0;
    private static final double TOLERANCE_YIELD = 0.1;
    private static final Lotto WINNING_LOTTO = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private static final BonusNumber WINNING_BONUS = new BonusNumber(7);

    private final LottoGameLogicService service = new LottoGameLogicService();

    @ParameterizedTest
    @MethodSource("provideRankCounts")
    @DisplayName("등수별 개수로 총 당첨금을 계산한다")
    void totalReward_withRankCounts_returnsExpected(Map<Rank, Integer> rankCounts, long reward) {
        // when
        long total = service.calculateTotalReward(rankCounts);
        // then
        assertThat(total).isEqualTo(reward);
    }

    @ParameterizedTest
    @MethodSource("provideCalculateYield")
    @DisplayName("구매 금액과 총 당첨금으로 수익률을 계산한다")
    void yield_withAmountAndReward_returnsExpected(long purchaseAmount, long totalReward, double expectedYield) {
        // when
        double yield = service.calculateYield(purchaseAmount, totalReward);
        // then
        assertThat(yield).isCloseTo(expectedYield, within(TOLERANCE_YIELD));
    }

    @Test
    @DisplayName("구매 금액이 0이면 수익률은 0.0이다")
    void yield_whenPurchaseAmountIsZero_returnsZero() {
        // when
        double yield = service.calculateYield(PURCHASE_AMOUNT_ZERO, ANY_TOTAL_REWARD);
        // then
        assertThat(yield).isEqualTo(ZERO_YIELD);
    }

    @ParameterizedTest
    @MethodSource("provideCalculateResult")
    @DisplayName("로또 티켓과 당첨 로또로 게임 결과를 계산한다")
    void result_withTicketsAndWinningLotto_calculatedCorrectly(LottoTickets tickets, int purchaseAmount) {
        // when
        GameResultDto result = service.calculateResult(tickets, new WinningLotto(WINNING_LOTTO, WINNING_BONUS), purchaseAmount);
        // then
        assertThat(result).isNotNull();
        assertThat(result.getTotalReward()).isGreaterThanOrEqualTo(MINIMUM_REWARD);
        assertThat(result.getYield()).isGreaterThanOrEqualTo(ZERO_YIELD);
    }

    private static Stream<Arguments> provideRankCounts() {
        return Stream.of(
                Arguments.of(createCounts(1, 0, 0, 0, 0, 0), 2_000_000_000L),
                Arguments.of(createCounts(0, 1, 0, 0, 0, 0), 30_000_000L),
                Arguments.of(createCounts(0, 0, 1, 0, 0, 0), 1_500_000L),
                Arguments.of(createCounts(0, 0, 0, 1, 0, 0), 50_000L),
                Arguments.of(createCounts(0, 0, 0, 0, 1, 0), 5_000L),
                Arguments.of(createCounts(0, 0, 0, 0, 0, 1), 0L),
                Arguments.of(createCounts(0, 1, 1, 2, 5, 9), 31_625_000L),
                Arguments.of(createCounts(1, 2, 3, 4, 5, 6), 2_064_725_000L),
                Arguments.of(createCounts(6, 5, 4, 3, 2, 1), 12_156_160_000L),
                Arguments.of(createCounts(9, 9, 9, 9, 9, 9), 18_283_995_000L));
    }

    private static Stream<Arguments> provideCalculateYield() {
        return Stream.of(
                Arguments.of(1_000L, 2_000_000_000L, 200_000_000.0),
                Arguments.of(1_000L, 30_000_000L, 3_000_000.0),
                Arguments.of(1_000L, 1_500_000L, 150_000.0),
                Arguments.of(1_000L, 50_000L, 5_000.0),
                Arguments.of(1_000L, 5_000L, 500.0),
                Arguments.of(1_000L, 0L, 0.0),
                Arguments.of(18_000L, 31_625_000L, 175_694.44),
                Arguments.of(17_000L, 2_064_725_000L, 12_145_441.18),
                Arguments.of(21_000L, 12_156_160_000L, 57_886_476.19),
                Arguments.of(54_000L, 18_283_995_000L, 33_859_250.0));
    }

    private static Stream<Arguments> provideCalculateResult() {
        return Stream.of(
                Arguments.of(createMockTickets(1), 1_000),
                Arguments.of(createMockTickets(5), 5_000),
                Arguments.of(createMockTickets(10), 10_000));
    }

    private static Map<Rank, Integer> createCounts(int first, int second, int third, int fourth, int fifth, int miss) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIRST, first);
        counts.put(Rank.SECOND, second);
        counts.put(Rank.THIRD, third);
        counts.put(Rank.FOURTH, fourth);
        counts.put(Rank.FIFTH, fifth);
        counts.put(Rank.MISS, miss);
        return counts;
    }

    private static LottoTickets createMockTickets(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        }
        return new LottoTickets(tickets);
    }
}