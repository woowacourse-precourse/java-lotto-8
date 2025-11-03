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

public class LottoGameUITest {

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
    @DisplayName("로또가 정상적으로 출력되어야 한다.")
    void 로또가_정상적으로_출력_되어야_한다() {
        LottoGameUI lottoGameUI = new LottoGameUI();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        lottoGameUI.printOutLotto(lotto);
        String output = outContent.toString().trim();
        assertThat(output).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }
    @Test
    @DisplayName("여러개 로또 출력테스트")
    void 여러개_로또_출력_테스트() {
        LottoGameUI lottoGameUI = new LottoGameUI();
        List<Lotto> lottoes = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );

        lottoGameUI.printOutLottoes(2, lottoes);
        String output = outContent.toString();
        assertThat(output).isEqualTo("""
                                
                2개를 구매했습니다.
                [1, 2, 3, 4, 5, 6]
                [7, 8, 9, 10, 11, 12]
                """);
    }
    @Test
    @DisplayName("정상입력까지 반복적으로 입력 받는다.")
    void 구매금액_입력_정상_테스트() {
        LottoGameUI lottoGameUI = new LottoGameUI();
        String input = "123\nabc\n7000";
        setInput(input);
        LottoGame lottoGame = new LottoGame();
        int purchaseAmount = lottoGameUI.readPurchaseAmount();
        Assertions.assertThat(purchaseAmount).isEqualTo(7000);
    }
}
