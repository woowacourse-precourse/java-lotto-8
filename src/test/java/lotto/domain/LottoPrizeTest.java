package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoPrizeTest {
    LottoPrize lottoPrize;

    @BeforeEach
    void setUp() {
        lottoPrize = new LottoPrize(5000);
    }

    @Test
    @DisplayName("로또 상금 객체를 생성한다")
    void 로또_상금_객체_생성_확인() {
        assertThat(lottoPrize).isNotNull();
    }

    @Test
    @DisplayName("상금과 구매금액을 비교하여 이익률을 계산한다.")
    void 이익률_계산_확인() {
        assertThat(lottoPrize.calculateProfit(8000)).isEqualTo(62.5);
    }
}
