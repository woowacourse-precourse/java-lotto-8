package lotto.Controller;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import lotto.Utils.InputParser;
import lotto.Utils.InputValidator;
import lotto.View.ConsoleInput;
import lotto.View.ConsoleOutput;
import lotto.View.ConsoleView;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoControllerTest {
    private PrintStream originalSystemOut;
    private ByteArrayOutputStream actualOutputStream;

    ConsoleView view = new ConsoleView(
            new ConsoleInput(),
            new ConsoleOutput());

    LottoController controller = new LottoController(
            view,
            new InputParser(),
            new InputValidator()
    );

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;

        actualOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(actualOutputStream));
    }

    @AfterEach
    void tearDown() {
        view.closeConsole();
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "6000\n1,2,3,4,5,6\n7",
        "1000\n10,20,30,40,41,42\n43",
        "10000\n5,15,25,35,45,1\n2"
    })
    @DisplayName("정상 입력 테스트")
    void LottoController_Run_ValidTest(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        assertDoesNotThrow(() -> {
            controller.run();
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "-1000\n1,2,3,4,5,6\n7",
        "1001\n1,2,3,4,5,6\n7",
        "1000\n1,2,3,4,5\n6",
        "1000\n1,2,3,4,5,6\n46",
        "1000\n1,2,3,4,5,6\n-1",
        "abc\n1,2,3,4,5,6\n7",
        "1000\n1,2,3,4,5,six\n7",
        "1000\n1,2,3,4,5,6\nseven"
    })
    @DisplayName("예외 입력 테스트")
    void LottoController_Run_InvalidTest(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            controller.run();
        } catch (Exception e) {
            // ignored
        }
        assert(actualOutputStream.toString().contains("[ERROR]"));
    }
}
