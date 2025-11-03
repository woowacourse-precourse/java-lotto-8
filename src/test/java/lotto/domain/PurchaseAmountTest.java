package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchaseAmountTest {

    @ParameterizedTest
    @ValueSource(strings = {"1000", "2000", "10000"})
    void 팩토리메서드_fromInput으로_문자열_금액을_받아_인스턴스를_생성한다(String input) {
        // when
        PurchaseAmount purchaseAmount = PurchaseAmount.fromInput(input);

        // then
        assertThat(purchaseAmount).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(longs = {1000L, 2000L, 10000L})
    void 팩토리메서드_from으로_long타입_금액을_받아_인스턴스를_생성한다(long input) {
        // when
        PurchaseAmount purchaseAmount = PurchaseAmount.from(input);

        // then
        assertThat(purchaseAmount).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {"천원", "1000원", "삼천"})
    void 구매금액이_숫자가_아닐경우_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> PurchaseAmount.fromInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자만 입력할 수 있습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1001", "1100", "1500", "1999"})
    void 구매금액이_1000원_단위가_아니면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> PurchaseAmount.fromInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("1,000원 단위로 입력해야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "500", "900", "-1000"})
    void 구매금액이_1000원_이상이_아니면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> PurchaseAmount.fromInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("1,000원 단위로 입력해야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(longs = {1000L, 5000L, 10000L})
    void 구매수량을_반환한다(long purchaseAmountInput) {
        // given
        PurchaseAmount purchaseAmount = PurchaseAmount.from(purchaseAmountInput);
        int expectedLottoCount = (int) (purchaseAmountInput / 1000);

        // when
        int purchasedLottoCount = purchaseAmount.purchasedLottoCount();

        // then
        assertThat(purchasedLottoCount).isEqualTo(expectedLottoCount);
    }
}