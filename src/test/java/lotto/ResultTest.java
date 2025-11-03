package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import java.util.EnumMap;
import java.util.Map;

class ResultTest {
    @Test void total_prize_and_yield_format() {
        Map<Rank,Integer> m = new EnumMap<>(Rank.class);
        m.put(Rank.FIFTH, 1); // 5,000원
        Result r = Result.of(m);
        assertThat(r.totalPrize()).isEqualTo(5_000L);
        assertThat(r.yieldRate(8_000)).isEqualTo("62.5%");
    }
}
