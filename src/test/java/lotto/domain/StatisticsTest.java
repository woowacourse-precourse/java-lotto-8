package lotto.domain;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.EnumMap;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StatisticsTest {

    @Test
    void statistics() {
        EnumMap<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.FIRST, 1);
        BigDecimal profitRate = new BigDecimal("100.0");

        Statistics statistics = new Statistics(rankCounts, profitRate);

        assertThat(statistics.getRankCounts().get(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.getProfitRate()).isEqualTo(profitRate);
    }
}