package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ChaserTest {

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        Chaser chaser = new Chaser();

        assertThatThrownBy(() -> chaser.purchaseLotto(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 1000원 단위이면 로또 구매 개수를 반환한다.")
    @Test
    void 구입_금액이_1000원_단위이면_로또_구매_개수를_반환한다() {
        Chaser chaser = new Chaser();

        int count = chaser.purchaseLotto(8000);

        assertThat(count).isEqualTo(8);
    }

    @DisplayName("로또를 지정한 개수만큼 생성한다.")
    @Test
    void 로또를_지정한_개수만큼_생성한다() {
        Chaser chaser = new Chaser();
        chaser.purchaseLotto(3000);

        chaser.tryToLotto(3);

        assertThat(chaser.getPurchasedLotto()).hasSize(3);
    }

    @DisplayName("당첨 결과를 정확히 계산한다.")
    @Test
    void 당첨_결과를_정확히_계산한다() {
        Chaser chaser = new Chaser();
        chaser.purchaseLotto(2000);
        // 수동으로 로또 생성 (테스트용)
        chaser.getPurchasedLotto().add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        chaser.getPurchasedLotto().add(new Lotto(List.of(1, 2, 3, 10, 11, 12)));

        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<LottoResult> results = chaser.compareWith(winningLotto);

        assertThat(results).hasSize(2);
        assertThat(results).contains(LottoResult.FIRST, LottoResult.FIFTH);
    }

    @DisplayName("수익률을 정확히 계산한다.")
    @Test
    void 수익률을_정확히_계산한다() {
        Chaser chaser = new Chaser();
        List<LottoResult> results = List.of(LottoResult.FIFTH);

        double returnRate = chaser.calculateReturnRate(results, 8000);

        assertThat(returnRate).isEqualTo(62.5);
    }

    @DisplayName("당첨 금액이 0원이면 수익률은 0%이다.")
    @Test
    void 당첨_금액이_0원이면_수익률은_0퍼센트이다() {
        Chaser chaser = new Chaser();
        List<LottoResult> results = List.of();

        double returnRate = chaser.calculateReturnRate(results, 8000);

        assertThat(returnRate).isEqualTo(0.0);
    }

    @DisplayName("여러 등수의 당첨 금액을 합산하여 수익률을 계산한다.")
    @Test
    void 여러_등수의_당첨_금액을_합산하여_수익률을_계산한다() {
        Chaser chaser = new Chaser();
        List<LottoResult> results = List.of(
                LottoResult.FIFTH,  // 5,000원
                LottoResult.FOURTH  // 50,000원
        );

        double returnRate = chaser.calculateReturnRate(results, 10000);

        assertThat(returnRate).isEqualTo(550.0);
    }
}
