package lotto.controller;

import java.util.Arrays;
import java.util.List;

public class Parser {

    private static final String DELIMITER = ",";

    public long parsePuchaseAmount(String rawUserInput) {
        try {
            return Long.parseLong(rawUserInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 숫자만 입력 가능합니다");
        }
    }

    public List<Integer> parseWinningNumbers(String rawUserInput) {
        try {
            return parseNumbers(rawUserInput);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 \",\"로 구분되는 숫자만 입력 가능합니다");
        }
    }

    public int parseBonusNumber(String rawUserInput) {
        try {
            return Integer.parseInt(rawUserInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자만 입력 가능합니다");
        }
    }

    private List<Integer> parseNumbers(String rawUserInput) {
        return Arrays.stream(rawUserInput.split(DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
