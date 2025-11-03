package lotto.Input;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    public static <T> T readLine(String prompt, InputStrategy<T> strategy){
        T result = null;
        while (true){
            try {
                System.out.println(prompt);
                String input = Console.readLine();
                T parsedInput = strategy.parseInput(input);
                strategy.validate(parsedInput);
                result = parsedInput;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }
            break;
        }
        return result;
    }
}
