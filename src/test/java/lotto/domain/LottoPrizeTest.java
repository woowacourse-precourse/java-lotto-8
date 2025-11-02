package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LottoPrizeTest {
    LottoPrize lottoPrize;

    @BeforeEach
    void setUp() {
        lottoPrize = new LottoPrize(5000);
    }

    @Test
    void 로또_상금_객체_생성_확인() {
        assertThat(lottoPrize).isNotNull();
    }

    @Test
    void 이익률_계산_확인() {
        assertThat(lottoPrize.calculateProfit(8000)).isEqualTo(62.5);
    }
}
