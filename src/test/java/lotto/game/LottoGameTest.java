package lotto.game;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.util.InputHandler;
import lotto.util.Parser;
import lotto.util.Printer;
import lotto.util.Reader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoGameTest extends NsTest {

    private LottoGame game;
    private InputHandler inputHandler;
    private Printer printer;
    private LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        inputHandler = new InputHandler(
                new Reader(),
                new Parser()
        );
        printer = new Printer();
        lottoMachine = new LottoMachine();
        game = new LottoGame(inputHandler, printer, lottoMachine);
    }

    @Test
    @DisplayName("유효한 입력일때 게임은 실행한다.")
    void shouldRunLottoGameWhenValidInput() {
        // given
        String purchaseAmount = "3000";
        String winningNumbers = "1,2,3,4,5,6";
        String bonusNumber = "7";

        // when
        // then
        assertSimpleTest(
                () -> {
                    run(purchaseAmount, winningNumbers, bonusNumber);
                    assertThat(output()).contains("3개를 구매했습니다.");
                }
        );
    }

    @Test
    @DisplayName("유효한 입력이 주어졌을떄 전체 플로우를 테스트한다.")
    void shouldTestTotalFlowWhenValidInput() {
        // given
        String purchaseAmount = "14000";
        String winningNumbers = "1,2,3,4,5,6";
        String bonusNumber = "7";

        // when
        // then
        assertSimpleTest(
                () -> {
                    run(purchaseAmount, winningNumbers, bonusNumber);
                    String output = output();

                    assertThat(output).contains("14개를 구매했습니다.");
                    assertThat(output).contains("당첨 통계");
                    assertThat(output).contains("---");
                }
        );
    }

    @Override
    protected void runMain() {
        game.run();
    }

}
