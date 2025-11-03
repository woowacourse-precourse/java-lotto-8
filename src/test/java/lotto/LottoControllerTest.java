package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoControllerTest {

    private LottoController lottoController;

    @BeforeEach
    void setUp() {
        lottoController = new LottoController();
    }

    @DisplayName("구입 금액을 로또 개수로 정확하게 변환한다.")
    @Test
    void 구입_금액을_로또_개수로_정확하게_변환한다() {
        assertThat(lottoController.moneyToLottoAmount(8000)).isEqualTo(8);
    }

    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoController.moneyToLottoAmount(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }
    
    @DisplayName("구입 금액이 0이거나 음수이면 예외가 발생한다.")
    @Test
    void 구입_금액이_0이거나_음수이면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoController.moneyToLottoAmount(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> lottoController.moneyToLottoAmount(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 통계를 정확하게 계산한다.")
    @Test
    void 당첨_통계를_정확하게_계산한다() {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonus = 7;
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 3개 일치
                new Lotto(List.of(1, 2, 3, 4, 11, 12)), // 4개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 12)),  // 5개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),   // 5개 + 보너스 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),   // 6개 일치
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 불일치
        );

        // when
        List<Integer> stats = lottoController.statisticsOnWinnings(purchasedLottos, winningLotto, bonus);

        // then
        // 3, 4, 5, 5+b, 6
        assertThat(stats).containsExactly(1, 1, 1, 1, 1);
    }

    @DisplayName("총수익률을 정확하게 계산한다.")
    @Test
    void 총수익률을_정확하게_계산한다() {
        // given
        int purchaseAmount = 8000;
        // 1개의 5등(3개 일치, 5000원) 당첨
        List<Integer> stats = List.of(1, 0, 0, 0, 0);

        // when
        double rateOfReturn = lottoController.calculateRateOfReturn(purchaseAmount, stats);

        // then
        assertThat(rateOfReturn).isEqualTo(62.5);
    }
    
    @DisplayName("당첨금이 0일 때 총수익률은 0이다.")
    @Test
    void 당첨금이_0일_때_총수익률은_0이다() {
        // given
        int purchaseAmount = 8000;
        List<Integer> stats = List.of(0, 0, 0, 0, 0);

        // when
        double rateOfReturn = lottoController.calculateRateOfReturn(purchaseAmount, stats);

        // then
        assertThat(rateOfReturn).isEqualTo(0.0);
    }
}
