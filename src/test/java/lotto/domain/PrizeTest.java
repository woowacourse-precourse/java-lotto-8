package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrizeTest {

    @DisplayName("두 Prize의 금액을 더하면 새로운 Prize가 생성된다")
    @Test
    void 두_Prize의_금액을_더하면_새로운_Prize가_생성된다() {
        Prize prize1 = Prize.from(1000L);
        Prize prize2 = Prize.from(2000L);

        Prize total = prize1.add(prize2);

        assertThat(total.getAmount()).isEqualTo(3000L);
    }

    @DisplayName("Prize에 정수를 곱하면 새로운 Prize가 생성된다")
    @Test
    void Prize에_정수를_곱하면_새로운_Prize가_생성된다() {
        Prize prize = Prize.from(500L);

        Prize multiplied = prize.multiply(4);

        assertThat(multiplied.getAmount()).isEqualTo(2000L);
    }
}
