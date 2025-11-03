package lotto.input;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    private Input() {
    }

    public static <T> T readValue(InputStrategy<T> strategy) {
        while (true) {
            try {
                return readAndValidateOnce(strategy);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static <T> T readAndValidateOnce(InputStrategy<T> strategy) {
        String input = readLine(strategy.prompt());
        T parsedInput = parse(input, strategy);
        strategy.validate(parsedInput);
        return parsedInput;
    }

    private static String readLine(String prompt) {
        System.out.println(prompt);
        return Console.readLine();
    }

    private static <T> T parse(String input, InputStrategy<T> strategy){
        return strategy.parseInput(input);
    }

}
