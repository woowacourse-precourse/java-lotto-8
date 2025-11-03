package lotto.domain;

import static org.assertj.core.api.Assertions.allOf;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.strategy.IssueStrategy;
import lotto.exception.ErrorCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoMachineTest {


    LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        IssueStrategy fixedIssueStrategy = () -> List.of(1, 2, 3, 4, 5, 6);
        lottoMachine = new LottoMachine(fixedIssueStrategy);
    }

    @DisplayName("로또 구매 성공")
    @Test
    void purchaseLottosTest() {
        // given
        int amount = 10_000;

        // when & then
        assertThatCode(() -> lottoMachine.purchaseLottos(amount))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또 구매 실패 - 잘못된 금액 입력시 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {   // given
            -1_000,         // 음수
            0,              // 0
            101_000         // 10만원 초과
    })
    void invalidPurchaseAmount(int amount) {
        // when & then
        assertThatThrownBy(() -> lottoMachine.purchaseLottos(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_PURCHASE_AMOUNT.getMessage());
    }

    @DisplayName("로또 구매 실패 - 잔돈이 발생하면 예외 발생")
    @Test
    void changeTest() {
        // given
        int amount = 1_500;

        // when & then
        assertThatThrownBy(() -> lottoMachine.purchaseLottos(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_PURCHASE_AMOUNT.getMessage());
    }
}