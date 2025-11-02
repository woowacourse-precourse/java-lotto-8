package lotto.util;

import java.util.List;
import java.util.stream.Collectors;

public final class Parser {
    private Parser() {}

    public static int parseValidatedInt(String input) {
        String t = input.trim();
        if (t.isEmpty()) throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
        if (t.contains(".")) throw new IllegalArgumentException("[ERROR] 정수만 입력할 수 있습니다.");
        try {
            return Integer.parseInt(t);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
        }
    }

    public static List<Integer> parseToIntList(List<String> items) {
        return items.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Parser::parseValidatedInt)
                .collect(Collectors.toList());
    }
}