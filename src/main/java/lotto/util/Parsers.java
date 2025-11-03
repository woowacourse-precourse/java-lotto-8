package lotto.util;

public final class Parsers {
    private Parsers() { }
    public static String trim(String s) {
        if (s == null) throw new IllegalArgumentException("[ERROR] 입력이 필요합니다.");
        return s.trim();
    }
}
