package lotto.utils;

import lotto.Config;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Parser {

    public int parseInteger(String input) throws NumberFormatException {
        return Integer.parseInt(input.trim());
    }


    public List<Integer> parseNumbers(String input) throws NumberFormatException {
        return Arrays.stream(input.split(Config.NUMBER_DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}