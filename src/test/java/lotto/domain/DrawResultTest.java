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
}
