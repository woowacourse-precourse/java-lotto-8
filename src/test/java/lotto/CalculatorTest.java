package lotto;

import lotto.domain.Lotto;
import lotto.enums.Rank;
import lotto.record.Result;
import lotto.record.WinNumber;
import lotto.service.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @DisplayName("개수 집계 테스트")
    @Test
    void evaluate_counts_by_rank() {
        WinNumber win = WinNumber.set(List.of(1, 2, 3, 4, 5, 6), 7);

        // 1등
        Lotto first = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        // 2등
        Lotto second = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        // 3등
        Lotto third = new Lotto(List.of(1, 2, 3, 4, 5, 45));
        // 4등
        Lotto fourth = new Lotto(List.of(1, 2, 3, 4, 44, 45));
        // 5등
        Lotto fifth = new Lotto(List.of(1, 2, 3, 44, 45, 45 - 1)); // 중복
        // 중복 수정
        Lotto fifthFixed = new Lotto(List.of(1, 2, 3, 40, 41, 42));
        // 탈락
        Lotto none = new Lotto(List.of(8, 9, 10, 11, 12, 13));

        List<Lotto> tickets = List.of(first, second, third, fourth, fifthFixed, none);

        Result result = calculator.evaluate(tickets, win);

        assertThat(result.count(Rank.FIRST)).isEqualTo(1);
        assertThat(result.count(Rank.SECOND)).isEqualTo(1);
        assertThat(result.count(Rank.THIRD)).isEqualTo(1);
        assertThat(result.count(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.count(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.count(Rank.NONE)).isEqualTo(1);

        long expected =
                Rank.FIRST.prize() +
                        Rank.SECOND.prize() +
                        Rank.THIRD.prize() +
                        Rank.FOURTH.prize() +
                        Rank.FIFTH.prize();
        assertThat(result.total()).isEqualTo(expected);
    }
}
