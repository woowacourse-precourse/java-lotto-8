package lotto.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class LottoPurchaseServiceTest {
    private final LottoGenerateService lottoGenerateService = new LottoGenerateService();
    private final LottoPurchaseService lottoPurchaseService = new LottoPurchaseService(lottoGenerateService);

    @Test
    void 로또_구매_금액이_로또_가격_단위가_아니면_예외가_발생한다() {
        int invalidInput = 1001;
        Assertions.assertThatThrownBy(() -> lottoPurchaseService.purchase(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_구매_금액이_최소_구매_금액_이상이_아니면_예외가_발생한다() {
        int invalidInput = 999;
        Assertions.assertThatThrownBy(() -> lottoPurchaseService.purchase(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_구매_금액만큼_로또가_구매되어야_한다() {
        int moneyToPurchase = 2000;
        Assertions.assertThat(lottoPurchaseService.purchase(moneyToPurchase))
                .hasSize(2);
    }
}
