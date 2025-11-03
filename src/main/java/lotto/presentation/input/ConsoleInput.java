package lotto.presentation.input;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInput implements Input{

    @Override
    public String readMessage() {
        String message = Console.readLine();
        validInput(message);
        return message;
    }
}
