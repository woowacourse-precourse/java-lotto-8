package lotto.game;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.error.GameException;
import lotto.lotto.LottoBundle;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoBundleMachineTest {

    private SoftAssertions softly;
    private LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        softly = new SoftAssertions();
        lottoMachine = new LottoMachine();
    }

    @Nested
    @DisplayName("buy() 테스트")
    class BuyTest {
        @Test
        @DisplayName("로또 10장을 구매 할 때 10개의 로또가 포함된 묶음이 반환된다")
        void shouldReturnBundleWithTenLottoWhenBuyingTenThousandWon() {
            // given
            Money purchaseMoney = new Money(10_000);

            // when
            LottoBundle purchasedLottoBundle = lottoMachine.buy(purchaseMoney);

            // then
            softly.assertThat(purchasedLottoBundle)
                    .isNotNull();
            softly.assertThat(purchasedLottoBundle.toString().split("\n"))
                    .hasSize(10);
            softly.assertAll();
        }

        @Test
        @DisplayName("로또 가격보다 낮은 금액으로 구매 시도 시 예외가 발생한다.")
        void shouldThrowExceptionWhenMoneyIsLessThanLottoPrice() {
            // given
            Money purchaseMoney = new Money(0);

            // when
            // then
            assertThatThrownBy(() -> lottoMachine.buy(purchaseMoney))
                    .isInstanceOf(GameException.class)
                    .hasMessage("[ERROR] 구매 금액은 로또 가격보다 많아야 합니다.");
        }
    }

}
