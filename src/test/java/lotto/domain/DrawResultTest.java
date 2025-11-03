package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DrawResultTest {
    private DrawResult drawResults;

    @BeforeEach
    void setUp() {
        drawResults = DrawResult.create();
    }

    @Test
    @DisplayName("모든 당첨의 초기값을 0으로 정상생성")
    void 모든_당첨의_초기값을_0으로_정상생성() {

        int firstCount = drawResults.countOf(WinningRules.FIRST);
        int secondCount = drawResults.countOf(WinningRules.SECOND);
        int thirdCount = drawResults.countOf(WinningRules.THIRD);
        int fourthCount = drawResults.countOf(WinningRules.FOURTH);
        int fifthCount = drawResults.countOf(WinningRules.FIFTH);
        int noWinCount = drawResults.countOf(WinningRules.NO_WIN);

        assertThat(firstCount).isEqualTo(0);
        assertThat(secondCount).isEqualTo(0);
        assertThat(thirdCount).isEqualTo(0);
        assertThat(fourthCount).isEqualTo(0);
        assertThat(fifthCount).isEqualTo(0);
        assertThat(noWinCount).isEqualTo(0);
    }

    @Test
    @DisplayName("지정 등수를 정상적으로 증가시킨다")
    void 지정_등수를_정상적으로_증가시킨다() {
        drawResults.addWinner(WinningRules.FIRST);

        int firstCount = drawResults.countOf(WinningRules.FIRST);

        assertThat(firstCount).isEqualTo(1);
    }

    @Test
    @DisplayName("여러 등수를 정상적으로 증가시킨다")
    void 여러_등수를_정상적으로_증가시킨다() {
        drawResults.addWinner(WinningRules.FIRST);
        drawResults.addWinner(WinningRules.FIRST);
        drawResults.addWinner(WinningRules.FIFTH);
        drawResults.addWinner(WinningRules.NO_WIN);
        drawResults.addWinner(WinningRules.FIRST);

        int firstCount = drawResults.countOf(WinningRules.FIRST);
        int fifthCount = drawResults.countOf(WinningRules.FIFTH);
        int noWinCount = drawResults.countOf(WinningRules.NO_WIN);

        assertThat(firstCount).isEqualTo(3);
        assertThat(fifthCount).isEqualTo(1);
        assertThat(noWinCount).isEqualTo(1);
    }

    @Test
    @DisplayName("총 상금 집계를 정상 수행")
    void 총_상금_집계를_정상_수행() {
        DrawResult result = DrawResult.create();
        for (int i = 0; i < 10; i++) {
            result.addWinner(WinningRules.FIRST);
        }
        result.addWinner(WinningRules.FOURTH);
        result.addWinner(WinningRules.FIFTH);

        long totalPrize = result.getTotalPrize();

        assertThat(totalPrize).isEqualTo(20_000_055_000L);
    }

    @Test
    @DisplayName("총 상금이 0원인 경우 0을 반환")
    void 총_상금이_0원인_경우_0을_반환() {
        DrawResult result = DrawResult.create();

        long totalPrize = result.getTotalPrize();

        assertThat(totalPrize).isZero();
    }

    @Test
    @DisplayName("총 수익률 계산을 정상 수행")
    void 총_수익률_계산을_정상_수행() {
        DrawResult result = DrawResult.create();
        result.addWinner(WinningRules.FIFTH);

        PurchaseAmount amount = PurchaseAmount.from("10000");

        double profitRae = result.calculateProfitRateBy(amount);

        assertThat(profitRae).isEqualTo(0.5);
    }

    @Test
    @DisplayName("총 상금이 0원인 경우 수익률 0을 반환")
    void 총_상금이_0원인_경우_수익률_0을_반환() {
        DrawResult result = DrawResult.create();
        PurchaseAmount amount = PurchaseAmount.from("10000");

        double profitRate = result.calculateProfitRateBy(amount);

        assertThat(profitRate).isZero();
    }
}
