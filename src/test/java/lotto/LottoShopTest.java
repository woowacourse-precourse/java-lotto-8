package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class LottoShopTest {

    @Test
    void 로또_구매_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoShop.getInstance().buyLotto(2500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
    }

    @Test
    void 로또_구매_금액이_1000원_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoShop.getInstance().buyLotto(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 최소 구입 금액은 1,000원입니다.");
    }

    @Test
    void 로또_구매_금액_입력이_올바르지_않으면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoShop.getInstance().buyLotto("1,000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 올바르지 않은 구입금액 입력입니다.");
    }
}
