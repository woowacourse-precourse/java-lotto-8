package lotto.util;

import java.util.*;

public final class Parsers {
    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final String RANGE_ERR = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    private Parsers() {}

    public static int parseMoney(String raw) {
        String s = requireNonBlank(raw, "[ERROR] 구입 금액을 입력해 주세요.");
        int money = toInt(s.trim(), "[ERROR] 구입 금액은 숫자여야 합니다.");
        if (money < 1000) throw new IllegalArgumentException("[ERROR] 최소 1,000원 이상이어야 합니다.");
        if (money % 1000 != 0) throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        return money;
    }

    public static Set<Integer> parseNumbers(String raw) {
        String s = requireNonBlank(raw, "[ERROR] 당첨 번호를 입력해 주세요.");
        List<Integer> list = splitToInts(s);
        if (list.size() != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        validateRange(list);
        validateDup(list);
        return new HashSet<>(list);
    }

    public static int parseBonus(String raw) {
        String s = requireNonBlank(raw, "[ERROR] 보너스 번호를 입력해 주세요.");
        int n = toInt(s.trim(), "[ERROR] 보너스 번호는 숫자여야 합니다.");
        if (n < MIN || n > MAX) throw new IllegalArgumentException(RANGE_ERR);
        return n;
    }

    private static List<Integer> splitToInts(String raw) {
        String[] parts = raw.split(",");
        List<Integer> out = new ArrayList<>(parts.length);
        for (String p : parts) out.add(toInt(p.trim(), "[ERROR] 숫자가 아닙니다."));
        return out;
    }

    private static int toInt(String s, String msg) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            throw new IllegalArgumentException(msg);
        }
    }

    private static void validateRange(List<Integer> xs) {
        for (int n : xs) if (n < MIN || n > MAX) throw new IllegalArgumentException(RANGE_ERR);
    }

    private static void validateDup(List<Integer> xs) {
        Set<Integer> set = new HashSet<>(xs);
        if (set.size() != xs.size()) throw new IllegalArgumentException("[ERROR] 중복 숫자는 허용되지 않습니다.");
    }

    private static String requireNonBlank(String s, String msg) {
        if (s == null || s.trim().isEmpty()) throw new IllegalArgumentException(msg);
        return s;
        // (else 없이 가드 리턴)
    }
}
