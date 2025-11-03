package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("소지금 테스트")
class WalletTest {

    @Test
    @DisplayName("유효한 금액으로 Wallet을 생성_검증")
    void 유효한_금액으로_Wallet을_생성_검증() {
        // given
        String validAmount = "8000";

        // when
        Wallet wallet = Wallet.of(validAmount);

        // then
        assertThat(wallet.getAmount()).isEqualTo(8000L);
    }
}