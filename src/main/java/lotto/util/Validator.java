package lotto.util;

//공통 유틸 / 검증 / 파서
public class Validator {
    public static void validateRange(int n, int min, int max) {
        if (n < min || n > max)
            throw new IllegalArgumentException("[ERROR] 범위 초과");
    }
}
