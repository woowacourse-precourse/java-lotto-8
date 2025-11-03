package lotto.domain.strategy;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomIssueStrategyTest {

    @DisplayName("랜덤으로 6자리 숫자를 1백만번 생성하면, 1~45의 숫자가 최소 한 번 이상은 나온다.")
    @Test
    void randomIssueTest() {
        // given
        int trial = 1_000_000;
        boolean[] isIssued = new boolean[45];
        IssueStrategy issueStrategy = new RandomIssueStrategy();

        // when
        for (int i = 0; i < trial; i++) {
            List<Integer> numbers = issueStrategy.issue();
            for (Integer number : numbers) {
                isIssued[number-1] = true; // 1~45를 벗어나면 ArrayIndexOutOfBoundsException 발생
            }
        }

        // then
        assertThat(isIssued).containsOnly(true); // 배열에 true만 존재함
    }
}
