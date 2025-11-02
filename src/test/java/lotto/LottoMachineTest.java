package lotto;

import java.util.HashSet;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;

public class LottoMachineTest {

    @Test
    void N장을_여청하면_N장을_반환한다() {
        LottoMachine m = new LottoMachine();

        List<Lotto> tickets = m.issueMany(6);
        assertThat(tickets).hasSize(6);
    }

    @RepeatedTest(5)
    void 한장에는_1부터_45까지_중복없이_6개가_오름차순으로_담긴다() {
        LottoMachine m = new LottoMachine();
        Lotto lotto = m.issueOne();
        List<Integer> numbers = lotto.numbers(); // 로또 번호 가져오기
        // 1. 개수 확인
        assertThat(numbers).hasSize(6);
        // 2. 범위 확인 (1~45)
        assertThat(numbers).allMatch(n -> n >= 1 && n <= 45);
        // 3. 중복 없음
        assertThat(new HashSet<>(numbers)).hasSize(6);
        // 4. 오름차순 정렬 확인
        assertThat(numbers).isSorted();
    }
}
