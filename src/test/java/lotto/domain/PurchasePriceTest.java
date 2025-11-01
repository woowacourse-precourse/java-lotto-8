package lotto.domain;

import static lotto.exception.ErrorMessageConstants.ERROR_MESSAGE_PREFIX;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import camp.nextstep.edu.missionutils.Randoms;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class PurchasePriceTest {

    @Nested
    @DisplayName("of()로 PurchasePrice 생성 시, value의 범위가 ")
    class ofRangeTest {

        @Test
        @DisplayName("PRICE_RANGE_MIN ~ PRICE_RANGE_MAX면 생성에 성공한다.")
        void of_range_success_test() {

            PurchasePrice purchasePrice = PurchasePrice.of(10_000);
            assertThat(purchasePrice.getValue()).isEqualTo(10_000);
        }

        @Test
        @DisplayName("PRICE_RANGE_MIN 보다 작다면 IllegalArgumentException 에러가 발생한다.")
        void of_range_min_fail_test() {

            int minUnderValue = PurchasePrice.getPriceRangeMin() - 1;
            assertThatThrownBy(() -> PurchasePrice.of(minUnderValue))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ERROR_MESSAGE_PREFIX);
        }

        @Test
        @DisplayName("PRICE_RANGE_MAX 보다 크다면 IllegalArgumentException 에러가 발생한다.")
        void of_range_max_fail_test() {

            int maxOverValue = PurchasePrice.getPriceRangeMax() + 1;
            assertThatThrownBy(() -> PurchasePrice.of(maxOverValue))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ERROR_MESSAGE_PREFIX);
        }
    }

    @Nested
    @DisplayName("of()로 PurchasePrice 생성 시, value가 ")
    class ofUnitTest {

        @Test
        @DisplayName("PRICE_UNIT 의 배수면 생성에 성공한다.")
        void of_unit_success_test() {

            int value = PurchasePrice.getPriceUnit() * 2;
            PurchasePrice purchasePrice = PurchasePrice.of(value);

            assertThat(purchasePrice.getValue()).isEqualTo(value);
        }

        @Test
        @DisplayName("PRICE_UNIT 의 배수가 아니면 IllegalArgumentException 에러가 발생한다.")
        void of_unit_fail_test() {

            int min = PurchasePrice.getPriceRangeMin();
            int max = PurchasePrice.getPriceRangeMax();
            int unit = PurchasePrice.getPriceUnit();
            int value;

            do {
                value = Randoms.pickNumberInRange(min, max);
            }
            while (value % unit == 0);

            int finalValue = value;
            assertThatThrownBy(() -> PurchasePrice.of(finalValue))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ERROR_MESSAGE_PREFIX);
        }
    }

    @Test
    @DisplayName("생성된 PurchasePrice로 부터 calculteLottoCount()를 통해 구매 수량을 구할 수 있다.")
    void calculateLottoCount_test() {

        PurchasePrice purchasePrice = PurchasePrice.of(10_000);
        int lottoCount = purchasePrice.calculateLottoCount();

        assertThat(lottoCount).isEqualTo(10);
    }
}