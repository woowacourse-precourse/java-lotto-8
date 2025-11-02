package lotto.util;

import java.util.*;
import java.util.stream.Collectors;

public final class Parser {
    private Parser() {}

    public static int parsePositiveInt(String s) {
        try {
            int v = Integer.parseInt(s.trim());
            if (v <= 0) throw new NumberFormatException();
            return v;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 유효한 양의 정수를 입력해 주세요.");
        }
    }

    public static List<Integer> parseSixNumbersCsv(String line) {
        try {
            List<Integer> list = Arrays.stream(line.split(","))
                    .map(String::trim).filter(t -> !t.isEmpty())
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
            if (list.size() != 6) throw new IllegalArgumentException("[ERROR] 쉼표로 구분된 6개 번호를 입력해 주세요.");
            return list;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 유효한 번호 형식이 아닙니다.");
        }
    }
}