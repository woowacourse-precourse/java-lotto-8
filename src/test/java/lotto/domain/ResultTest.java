package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ResultTest {

    @Test
    @DisplayName("초기 카운트는 0, 추가하면 카운트 증가")
    void add_and_getCount() {
        Result result = new Result();
        assertThat(result.getCount(Rank.FIFTH)).isZero();
        result.add(Rank.FIFTH);
        result.add(Rank.FIFTH);
        result.add(Rank.FOURTH);
        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(2);
        assertThat(result.getCount(Rank.FOURTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("총 상금 합산")
    void total_prize() {
        Result result = new Result();
        result.add(Rank.FIRST);
        result.add(Rank.THIRD);
        result.add(Rank.FIFTH);
        int total = Rank.FIRST.getPrize() + Rank.THIRD.getPrize() + Rank.FIFTH.getPrize();
        assertThat(result.getTotalPrize()).isEqualTo(total);
    }

    @Test
    @DisplayName("stats는 불변 맵")
    void stats_unmodifiable() {
        Result result = new Result();
        assertThatThrownBy(() -> result.getStats().put(Rank.FIFTH, 10))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}