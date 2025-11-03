package lotto.domain;

import lotto.config.LottoConfig;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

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
    @ValueSource(ints = {5000, 8000})
    @DisplayName("구입 금액만큼 로또를 발행해야 한다")
    void purchaseLotto_ShouldReturnCorrectCount(int purchaseAmount) {
        // given
        int expectedCount = purchaseAmount / LottoConfig.LOTTO_PRICE.getValue();

        // when
        Lottos purchasedLottos = lottoStore.purchaseLotto(purchaseAmount);

        // then
        assertThat(purchasedLottos.getCount()).isEqualTo(expectedCount);
    }

    @ParameterizedTest
    @ValueSource(ints = {1500, 2300, 1001})
    @DisplayName("구입 금액이 1,000원 단위가 아닐 경우 예외가 발생한다")
    void purchaseLotto_ShouldThrowException_WhenNotMultipleOf1000(int invalidAmount) {
        // when & then
        assertThatThrownBy(() -> lottoStore.purchaseLotto(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage(1000));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 500, 999})
    @DisplayName("구입 금액이 1,000원 미만일 경우 예외가 발생한다")
    void purchaseLotto_ShouldThrowException_WhenLessThan1000(int invalidAmount) {
        // when & then
        assertThatThrownBy(() -> lottoStore.purchaseLotto(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_AMOUNT_MINIMUM.getMessage(1000));
    }

    private static class TestLottoNumberGenerator implements LottoNumberGenerator {
        private int callCount = 0;

        @Override
        public List<Integer> generate() {
            callCount++;
            // 테스트에 필요한 유효한 로또 번호 반환
            return List.of(1, 2, 3, 4, 5, 6);
        }

        public int getCallCount() {
            return callCount;
        }
    }

    @Test
    @DisplayName("구입 금액만큼 번호 생성기(generate)를 호출해야 한다")
    void purchaseLotto_ShouldCallGeneratorCorrectTimes() {
        // given
        int purchaseAmount = 7000;
        int expectedCalls = 7;

        // test 객체 생성 및 LottoStore에 주입
        TestLottoNumberGenerator testGenerator = new TestLottoNumberGenerator();
        LottoStore customLottoStore = new LottoStore(testGenerator);

        // when
        customLottoStore.purchaseLotto(purchaseAmount);

        // then
        assertThat(testGenerator.getCallCount()).isEqualTo(expectedCalls);
    }
}

