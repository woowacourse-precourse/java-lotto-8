package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.NumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoIssuerTest {

    @DisplayName("구입 금액이 1000원 단위일 때 금액/1000 만큼 로또를 발행한다")
    @Test
    void 발행_수량은_금액_천원단위로_계산() {
        NumberGenerator fake = fake(List.of(1,2,3,4,5,6)); // 어떤 값이든 사이즈만 검증
        List<Lotto> tickets = LottoIssuer.issueTickets(8000, fake);
        assertThat(tickets).hasSize(8);
    }

    @DisplayName("각 티켓은 제너레이터가 제공한 6개 숫자로 생성되며 로또 내부에서 오름차순 정렬된다")
    @Test
    void 제너레이터_숫자로_티켓_생성() {
        NumberGenerator fake = fake(
                List.of(8, 1, 42, 31, 11, 41),
                List.of(3, 5, 11, 16, 32, 38)
        );
        List<Lotto> tickets = LottoIssuer.issueTickets(2000, fake);

        assertThat(tickets).hasSize(2);
        assertThat(tickets.get(0).getNumbers()).containsExactly(1, 8, 11, 31, 41, 42); // 정렬 확인
        assertThat(tickets.get(1).getNumbers()).containsExactly(3, 5, 11, 16, 32, 38);
    }

    @DisplayName("구입 금액이 1000 미만이거나 1000으로 나누어떨어지지 않으면 예외가 발생한다")
    @Test
    void 금액_유효성_검증() {
        NumberGenerator fake = fake(List.of(1,2,3,4,5,6));
        assertThatThrownBy(() -> LottoIssuer.issueTickets(0, fake))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoIssuer.issueTickets(1500, fake))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // --- 테스트 전용 Fake 제너레이터 ---
    private static NumberGenerator fake(List<Integer>... sequences) {
        Deque<List<Integer>> q = new ArrayDeque<>(List.of(sequences));
        List<Integer> last = sequences[sequences.length - 1];
        return () -> {
            if (q.isEmpty()) return last; // 마지막 시퀀스를 계속 반환
            return q.removeFirst();
        };
    }
}
