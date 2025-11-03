package lotto.View;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ConsoleInputTest {
    private PrintStream originalSystemOut;
    ConsoleInput input = new ConsoleInput();

    @BeforeEach
    void setUp() {
        originalSystemOut = System.out;
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalSystemOut);
        Console.close();
    }

    @Test
    @DisplayName("사용자 입력 텍스트를 정상적으로 읽어오는지 테스트")
    void ConsoleInput_readText() {
        String testUserInputText = "test";

        System.setIn(new ByteArrayInputStream(testUserInputText.getBytes()));

        String actualReturnText = input.readText();

        Assertions.assertEquals(testUserInputText, actualReturnText);
    }
}
