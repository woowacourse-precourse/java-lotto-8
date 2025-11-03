package lotto.input;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    public static <T> T readValue(String prompt, InputStrategy<T> strategy){
        while (true){
            try {
                return readAndValidateOnce(prompt, strategy);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static <T> T readAndValidateOnce(String prompt, InputStrategy<T> strategy){
        System.out.println(prompt);
        String input = Console.readLine();
        T parsedInput = strategy.parseInput(input);
        strategy.validate(parsedInput);
        return parsedInput;
    }
}
