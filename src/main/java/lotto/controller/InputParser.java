package lotto.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputParser {

    public int parseNumberInput(String numberInput) {
        int number;

        try {
            number = Integer.parseInt(numberInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값을 입력했습니다.");
        }

        return number;
    }

    public List<Integer> parseWinnerNumber(String winnerNumber) {
        List<Integer> parsedWinnerNumber = new ArrayList<>();
        List<String> temporaryParsedToString;

        temporaryParsedToString = Arrays.asList(winnerNumber.split(","));

        for (String s : temporaryParsedToString) {
            try {
                parsedWinnerNumber.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값을 넣었습니다");
            }
        }

        return parsedWinnerNumber;
    }
}
