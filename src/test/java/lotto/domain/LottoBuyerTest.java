package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoBuyerTest {

    @DisplayName("로또 구매자를 생성할 때, 구입 금액이 1,000원으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @Test
    void createBuyerWithInvalidPurchaseUnit() {
        String invalidPurchaseAmount = "1500";
        int lottoPrice = 1000;
        assertThatThrownBy(() -> new LottoBuyer(invalidPurchaseAmount, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "1000a"})
    void createBuyerByNotNumber(String input) {
        int lottoPrice = 1000;
        assertThatThrownBy(() -> new LottoBuyer(input, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 숫자여야 합니다.");
    }

    @DisplayName("구입 금액이 0보다 작거나 같으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    void createBuyerWithZeroOrNegativeAmount(String input) {
        int lottoPrice = 1000;
        assertThatThrownBy(() -> new LottoBuyer(input, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 0보다 커야 합니다.");
    }

    @DisplayName("구입 금액에 해당하는 로또 개수를 계산한다.")
    @Test
    void calculateLottoCount() {
        // given
        String purchaseAmount = "8000";
        int lottoPrice = 1000;
        LottoBuyer buyer = new LottoBuyer(purchaseAmount, lottoPrice);

        // when
        int lottoCount = buyer.getLottoCount();

        // then
        assertThat(lottoCount).isEqualTo(8);
    }

    @DisplayName("주어진 팩토리를 사용하여 로또를 구매하고, 구매한 로또들을 반환한다.")
    @Test
    void buyLottosWithFactory() {
        // given
        LottoBuyer buyer = new LottoBuyer("2000", 1000);
        // 항상 [1, 2, 3, 4, 5, 6] 로또만 생성하는 가짜 팩토리(stub)를 만든다.
        LottoFactory stubFactory = () -> new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        buyer.buyLottos(stubFactory);
        List<Lotto> purchasedLottos = buyer.getLottos();

        // then
        assertThat(purchasedLottos).hasSize(2);
        // Lotto 클래스에 getNumbers() 같은 getter가 있다고 가정합니다.
        // 이 테스트를 통과시키려면 Lotto 클래스에 public List<Integer> getNumbers() { return numbers; } 와 같은 메서드가 필요합니다.
        assertThat(purchasedLottos.get(0).getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        assertThat(purchasedLottos.get(1).getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}