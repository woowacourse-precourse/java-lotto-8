package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest extends NsTest {

    private final LottoMachine lottoMachine = new LottoMachine();

    @Test
    @DisplayName("요청한 개수만큼 로또 티켓이 정상 생성된다.")
    void 로또_티켓_개수_테스트() {
        assertSimpleTest(() -> {
            List<Lotto> tickets = lottoMachine.generateTickets(5);

            assertThat(tickets).hasSize(5);
            assertThat(tickets.get(0).getNumbers())
                    .hasSize(6)
                    .allMatch(n -> n >= 1 && n <= 45)
                    .doesNotHaveDuplicates();
        });
    }

    private final LottoMachine machine = new LottoMachine();

    @DisplayName("로또 당첨 번호와 보너스 번호 기준으로 등수를 정확히 계산한다.")
    @Test
    void calculateRank_등수별_정상작동() {
        assertSimpleTest(() -> {
            List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
            int bonus = 7;

            // 1등: 6개 일치
            Rank first = invokeCalculateRank(new Lotto(List.of(1, 2, 3, 4, 5, 6)), winningNumbers, bonus);
            assertThat(first).isEqualTo(Rank.FIRST);

            // 2등: 5개 + 보너스 번호 일치
            Rank second = invokeCalculateRank(new Lotto(List.of(1, 2, 3, 4, 5, 7)), winningNumbers, bonus);
            assertThat(second).isEqualTo(Rank.SECOND);

            // 3등: 5개 일치
            Rank third = invokeCalculateRank(new Lotto(List.of(1, 2, 3, 4, 5, 9)), winningNumbers, bonus);
            assertThat(third).isEqualTo(Rank.THIRD);

            // 4등: 4개 일치
            Rank fourth = invokeCalculateRank(new Lotto(List.of(1, 2, 3, 4, 8, 9)), winningNumbers, bonus);
            assertThat(fourth).isEqualTo(Rank.FOURTH);

            // 5등: 3개 일치
            Rank fifth = invokeCalculateRank(new Lotto(List.of(1, 2, 3, 8, 9, 10)), winningNumbers, bonus);
            assertThat(fifth).isEqualTo(Rank.FIFTH);

            // 꽝: 2개 이하
            Rank none = invokeCalculateRank(new Lotto(List.of(1, 2, 8, 9, 10, 11)), winningNumbers, bonus);
            assertThat(none).isEqualTo(Rank.NONE);
        });
    }

    /** private / protected 메서드 호출을 위한 Reflection 접근 */
    private Rank invokeCalculateRank(Lotto lotto, List<Integer> win, int bonus) {
        try {
            var method = LottoMachine.class.getDeclaredMethod("calculateRank", Lotto.class, List.class, int.class);
            method.setAccessible(true);
            return (Rank) method.invoke(machine, lotto, win, bonus);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void runMain() {
        // NsTest 요구사항 — 실행 없음
    }
}
