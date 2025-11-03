package lotto.support;

public final class MoneyParser {
    private MoneyParser() {}

    /** 공백 트림 + 숫자만 검증. (음수/기호/소수점/빈값 전부 거절) */
    public static int parse(String raw) {
        if (raw == null) throw error("입력이 비어있습니다.");
        String s = raw.trim();
        if (s.isEmpty()) throw error("입력이 비어있습니다.");
        if (!s.matches("\\d+")) throw error("숫자만 입력 가능합니다.");
        return Integer.parseInt(s);
    }

    private static IllegalArgumentException error(String msg) {
        return new IllegalArgumentException("[ERROR] " + msg);
    }
}
