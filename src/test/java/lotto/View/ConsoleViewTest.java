package lotto.View;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ConsoleViewTest {
    private PrintStream originalSystemOut;
    private ByteArrayOutputStream actualOutputStream;

    private ConsoleInput input;
    private ConsoleOutput output;
    private ConsoleView view;

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;

        actualOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(actualOutputStream));

        input = new ConsoleInput();
        output = new ConsoleOutput();
        view = new ConsoleView(input, output);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        Console.close();
    }

    @Test
    @DisplayName("출력 후 입력을 정상적으로 받는지 테스트")
    void ConsoleView_printAndGetInputTest() {
        String testInputPrintText = "텍스트를 입력해 주세요.";
        String expectedInputPrintText = testInputPrintText + System.lineSeparator();
        String testUserInputText = "테스트 입력 텍스트";

        System.setIn(new ByteArrayInputStream(testUserInputText.getBytes()));

        String actualUserInput = view.printAndGetInput(testInputPrintText);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
        Assertions.assertEquals(testUserInputText, actualUserInput);
    }

    @Test
    @DisplayName("일반 메세지 출력 테스트")
    void ConsoleOutput_printText() {
        String expectedInputPrintText = "test";

        view.printText(expectedInputPrintText);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
    }

    @Test
    @DisplayName("에러 출력 테스트")
    void ConsoleView_printErrorTest() {
        String expectedErrorPrintText = "[ERROR] 잘못된 입력입니다." + System.lineSeparator();
        String errorMessage = "잘못된 입력입니다.";

        view.printError(errorMessage);

        System.setOut(System.out);
        Assertions.assertEquals(expectedErrorPrintText, actualOutputStream.toString());
    }
}
