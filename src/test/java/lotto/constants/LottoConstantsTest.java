package lotto.constants;

import static lotto.constants.LottoConstants.FIFTH_PRIZE;
import static lotto.constants.LottoConstants.FIRST_PRIZE;
import static lotto.constants.LottoConstants.FOURTH_PRIZE;
import static lotto.constants.LottoConstants.LOTTO_PRICE;
import static lotto.constants.LottoConstants.MAX_NUMBER;
import static lotto.constants.LottoConstants.MIN_NUMBER;
import static lotto.constants.LottoConstants.NUMBER_COUNT;
import static lotto.constants.LottoConstants.SECOND_PRIZE;
import static lotto.constants.LottoConstants.THIRD_PRIZE;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoConstantsTest {

    @DisplayName("로또 번호 범위 상수가 올바르게 정의되어 있다")
    @Test
    void 로또_번호_범위_상수_검증() {
        assertThat(MIN_NUMBER).isEqualTo(1);
        assertThat(MAX_NUMBER).isEqualTo(45);
    }

    @DisplayName("로또 번호 개수 상수가 올바르게 정의되어 있다")
    @Test
    void 로또_번호_개수_상수_검증() {
        assertThat(NUMBER_COUNT).isEqualTo(6);
    }

    @DisplayName("로또 가격 상수가 올바르게 정의되어 있다")
    @Test
    void 로또_가격_상수_검증() {
        assertThat(LOTTO_PRICE).isEqualTo(1000);
    }

    @DisplayName("당첨 등급별 금액 상수가 올바르게 정의되어 있다")
    @Test
    void 당첨_등급별_금액_상수_검증() {
        assertThat(FIRST_PRIZE).isEqualTo(2_000_000_000L);
        assertThat(SECOND_PRIZE).isEqualTo(30_000_000L);
        assertThat(THIRD_PRIZE).isEqualTo(1_500_000L);
        assertThat(FOURTH_PRIZE).isEqualTo(50_000L);
        assertThat(FIFTH_PRIZE).isEqualTo(5_000L);
    }
}

