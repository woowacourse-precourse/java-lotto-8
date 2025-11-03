package lotto.domain.strategy;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class CustomGenerate implements NumberGenerateStrategy {

    @Override
    public List<Integer> generateNumbers() {
        String input = getUserInput();
        return parseNumbers(input);
    }

    @Override
    public Integer generateNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = getUserInput();
        return Integer.parseInt(input.trim());
    }

    private String getUserInput() {
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    private List<Integer> parseNumbers(String input) {
        String[] parts = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            numbers.add(Integer.parseInt(part.trim()));
        }
        return numbers;
    }
}
