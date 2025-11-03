package lotto;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoGameTest {
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;
    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        Console.close();
    }

    void setInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }

    @Test
    @DisplayName("숫자가 아닌 값을 구매 금액으로 입력한경우 예외가 발생해야한다.")
    void 숫자가_아닌_구매금액_입력은_예외() {
        String invalidInput = "abc";
        LottoGame lottoGame = new LottoGame();
        Assertions.assertThatThrownBy(() -> lottoGame.validateNumeric(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("천원단위가 아닌 구매금액도 예외가 발생해야한다.")
    void 단위가_맞지_않는_구매금액_입력도_예외() {
        LottoGame lottoGame = new LottoGame();
        Assertions.assertThatThrownBy(() -> lottoGame.validatePurchaseAmount(753))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정상입력까지 반복적으로 입력 받는다.")
    void 구매금액_입력_정상_테스트() {
        String input = "123\nabc\n7000";
        setInput(input);
        LottoGame lottoGame = new LottoGame();
        int purchaseAmount = lottoGame.readPurchaseAmount();
        Assertions.assertThat(purchaseAmount).isEqualTo(7000);
    }

    @Test
    @DisplayName("정확한 개수의 로또가 발급되어야 한다.")
    void 정확한_개수의_로또가_발급되어야_한다() {
        LottoGame lottoGame = new LottoGame();
        List<Lotto> lottos = lottoGame.issueLottoes(5);
        assertThat(lottos.size()).isEqualTo(5);
    }

    @Test
    @DisplayName("로또가 정상적으로 출력되어야 한다.")
    void 로또가_정상적으로_출력_되어야_한다() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        LottoGame lottoGame = new LottoGame();
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        lottoGame.printOutLotto(lotto);
        String output = outContent.toString().trim();
        assertThat(output).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }
}
