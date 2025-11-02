package lotto.domain;

import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoStoreTest {
    private LottoStore lottoStore;

    @BeforeEach
    void setUp() {
        LottoNumberGenerator lottoNumberGenerator = new RandomLottoNumberGenerator();
        lottoStore = new LottoStore(lottoNumberGenerator);
    }

    @ParameterizedTest
    @ValueSource(ints = {5000})
    @DisplayName("구입 금액만큼 로또를 발행해야 한다")
    void purchaseLotto_ShouldReturnCorrectCount(int purchaseAmount) {
        // when
        Lottos purchasedLottos = lottoStore.purchaseLotto(purchaseAmount);

        // then
        assertThat(purchasedLottos.getCount()).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(ints = {1500, 2300, 1001})
    @DisplayName("구입 금액이 1,000원 단위가 아닐 경우 예외가 발생한다")
    void purchaseLotto_ShouldThrowException_WhenNotMultipleOf1000(int invalidAmount) {
        // when & then
        assertThatThrownBy(() -> lottoStore.purchaseLotto(invalidAmount)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage(1000));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 500, 999})
    @DisplayName("구입 금액이 1,000원 미만일 경우 예외가 발생한다")
    void purchaseLotto_ShouldThrowException_WhenLessThan1000(int invalidAmount) {
        // when & then
        assertThatThrownBy(() -> lottoStore.purchaseLotto(invalidAmount)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_AMOUNT_MINIMUM.getMessage(1000));
    }
}

