package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import java.util.List;
import java.util.Set;

class LottoBundleTest {
    @Test void evaluate_counts_ranks() {
        WinningNumbers w = new WinningNumbers(Set.of(1,2,3,4,5,6), 7);
        Lotto a = new Lotto(List.of(1,2,3,4,5,7)); // 2등
        Lotto b = new Lotto(List.of(1,2,3,4,5,8)); // 3등
        Result result = LottoBundle.of(List.of(a,b)).evaluate(w);
        assertThat(result.countOf(Rank.SECOND)).isEqualTo(1);
        assertThat(result.countOf(Rank.THIRD)).isEqualTo(1);
    }
}
