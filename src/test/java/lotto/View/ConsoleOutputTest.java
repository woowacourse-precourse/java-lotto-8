package lotto.View;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ConsoleOutputTest {
    private PrintStream originalSystemOut;
    private ByteArrayOutputStream actualOutputStream;

    private ConsoleOutput output;

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;

        actualOutputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(actualOutputStream));

        output = new ConsoleOutput();
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        Console.close();
    }

    @Test
    @DisplayName("일반 메세지 출력 테스트")
    void ConsoleOutput_printText() {
        String expectedInputPrintText = "test";

        output.printText(expectedInputPrintText);

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
    }

    @Test
    @DisplayName("에러메세지 출력 테스트")
    void  ConsoleOutput_printError() {
        String expectedInputPrintText = "[ERROR] Invalid input." + System.lineSeparator();

        output.printError("Invalid input.");

        System.setOut(System.out);
        Assertions.assertEquals(expectedInputPrintText, actualOutputStream.toString());
    }
}
