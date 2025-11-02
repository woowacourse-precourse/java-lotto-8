package lotto.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Map;
import java.util.EnumMap;
import java.util.Arrays;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoTicketsTest {
    @Test
    void 로또_티켓_생성_테스트() {
        Lotto lotto1 = LottoFixture.createLotto(1, 2, 3, 4, 5, 6);
        Lotto lotto2 = LottoFixture.createLotto(1, 2, 3, 4, 5, 6);
        List<Lotto> sampleLottos = List.of(lotto1, lotto2);

        LottoTickets tickets = new LottoTickets(sampleLottos);

        assertThat(tickets.size()).isEqualTo(2);
    }

    @ParameterizedTest(name = "[{0}]")
    @MethodSource("provideWinningResultScenarios")
    void 당첨_통계_테스트(String descrption, List<Lotto> lotto, Map<Rank, Long> expectedResults) {
        WinningLotto winning = new WinningLotto(
                LottoFixture.createLotto(1, 2, 3, 4, 5, 6),
                new LottoNumber(7)
        );

        LottoTickets tickets = new LottoTickets(lotto);

        LottoResult winningResults = tickets.calculateWinningResults(winning);

        assertThat(winningResults.getWinningResults()).isEqualTo(expectedResults);
    }

    private static Stream<Arguments> provideWinningResultScenarios() {
        return Stream.of(
                Arguments.of(
                        "혼합 당첨",
                        List.of(
                                LottoFixture.createLotto(1, 2, 3, 4, 5, 6),
                                LottoFixture.createLotto(1, 2, 3, 4, 5, 7),
                                LottoFixture.createLotto(1, 2, 3, 43, 44, 45),
                                LottoFixture.createLotto(40, 41, 42, 43, 44, 45)
                        ),
                        createExpectedResults(1, 1, 0, 0, 1, 1)
                ),
                Arguments.of(
                        "엣지 케이스: 당첨 없음",
                        List.of(
                                LottoFixture.createLotto(22, 23, 24, 25, 26, 27),
                                LottoFixture.createLotto(28, 29, 30, 31, 32, 33),
                                LottoFixture.createLotto(34, 35, 36, 37, 38, 39),
                                LottoFixture.createLotto(40, 41, 42, 43, 44, 45)
                        ),
                        createExpectedResults(0, 0, 0, 0, 0, 4)
                ),
                Arguments.of(
                        "엣지 케이스: 모든 등수 당첨",
                        List.of(
                                LottoFixture.createLotto(1, 2, 3, 4, 5, 6),
                                LottoFixture.createLotto(1, 2, 3, 4, 5, 7),
                                LottoFixture.createLotto(1, 2, 3, 4, 5, 8),
                                LottoFixture.createLotto(1, 2, 3, 4, 44, 45),
                                LottoFixture.createLotto(1, 2, 3, 43, 44, 45),
                                LottoFixture.createLotto(40, 41, 42, 43, 44, 45)
                        ),
                        createExpectedResults(1, 1, 1, 1, 1, 1)
                )
        );
    }

    private static Map<Rank, Long> createExpectedResults(long first, long second, long third, long fourth, long fifth, long miss) {
        Map<Rank, Long> resultCounts = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values()).forEach(rank -> resultCounts.put(rank, 0L));

        resultCounts.put(Rank.FIRST, first);
        resultCounts.put(Rank.SECOND, second);
        resultCounts.put(Rank.THIRD, third);
        resultCounts.put(Rank.FOURTH, fourth);
        resultCounts.put(Rank.FIFTH, fifth);
        resultCounts.put(Rank.MISS, miss);

        return resultCounts;
    }
}
