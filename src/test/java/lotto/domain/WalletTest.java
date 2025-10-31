package lotto.domain;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WalletTest {

    @Test
    void wallet_Success() {
        assertThatCode(() -> new Wallet(new Money(1_000L)))
                .doesNotThrowAnyException();
    }

    @Test
    void wallet_FailNull() {
        assertThatThrownBy(() -> new Wallet(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("[ERROR] 초기 투자금은 null 일 수 없습니다");
    }

    @Test
    void spend_Success() {
        Wallet wallet8000 = new Wallet(new Money(8_000L));

        assertThatCode(() -> wallet8000.spend(8))
                .doesNotThrowAnyException();

        assertThatThrownBy(() -> wallet8000.spend(1))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("잔액이 부족합니다");
    }

    @Test
    void spend_NotModifyInitialInvestment() {
        Wallet wallet8000 = new Wallet(new Money(8_000L));

        wallet8000.spend(5);

        assertThat(wallet8000.getInitialInvestment().getAmount()).isEqualByComparingTo("8000");
    }

    @Test
    void spend_NotEnoughMoney() {
        Wallet wallet8000 = new Wallet(new Money(8_000L));

        assertThatThrownBy(() -> wallet8000.spend(9))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("잔액이 부족합니다");
    }

    @Test
    void getPurchaseCount_Success() {
        Wallet wallet8000 = new Wallet(new Money(8_000L));

        int purchaseCount = wallet8000.getPurchaseCount();

        assertThat(purchaseCount).isEqualTo(8);
    }
}