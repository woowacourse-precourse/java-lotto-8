package lotto.service;

import lotto.config.constants.LottoConstants;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.Rank;
import lotto.domain.result.LottoResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("구매 금액이 0원 이하이면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, -1000})
    void purchaseLottosByZeroOrNegativeAmount(int invalidAmount) {
        assertThatThrownBy(() -> lottoService.purchaseLottos(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매 금액이 로또 가격(1000원)의 배수가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {100, 999, 1001, 2500})
    void purchaseLottosByInvalidAmount(int invalidAmount) {
        assertThatThrownBy(() -> lottoService.purchaseLottos(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("유효한 금액으로 구매 시, 금액에 맞는 Lottos 객체를 반환해야 한다.")
    @Test
    void purchaseLottosWithValidAmount() {
        int purchaseAmount = 3000;
        int expectedLottoCount = purchaseAmount / LottoConstants.LOTTO_PRICE; // 3개

        Lottos lottos = lottoService.purchaseLottos(purchaseAmount);

        assertThat(lottos).isNotNull();
        assertThat(lottos.getCount()).isEqualTo(expectedLottoCount);
    }

    @DisplayName("구매 로또와 당첨 번호를 입력하면 LottoResult 객체를 정확히 반환해야 한다.")
    @Test
    void calculateResultWithValidInputs() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        // 5등 1개, 2등 1개, 꽝 1개
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(20, 30, 40, 41, 42, 43))
        );
        Lottos lottos = new Lottos(purchasedLottos);

        long totalPurchaseAmount = 3 * LottoConstants.LOTTO_PRICE; // 3000
        long expectedPrize = Rank.THIRD.getPrize() + Rank.FIFTH.getPrize(); // 1,505,000
        double rawRate = (double) expectedPrize / totalPurchaseAmount * 100;
        double expectedProfitRate = Math.round(rawRate * 100) / 100.0; // 501.67

        LottoResult result = lottoService.calculateResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getWinningCounts()).containsEntry(Rank.THIRD, 1L);
        assertThat(result.getWinningCounts()).containsEntry(Rank.FIFTH, 1L);

        assertThat(result.getProfitRate()).isEqualTo(expectedProfitRate);
    }
}
