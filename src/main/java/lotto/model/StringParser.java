package lotto.model;

import java.util.Arrays;
import java.util.List;

public class StringParser {
    public static int parseInt(String text) throws IllegalArgumentException{
        try{
            return Integer.parseInt(text);
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("올바른 숫자 형식을 입력해 주세요.");
        }
    }

    public static List<Integer> splitToIntArray(String numbersText) throws IllegalArgumentException{
        return Arrays.stream(numbersText.split(","))
                .map(StringParser::parseInt)
                .toList();
    }
}
