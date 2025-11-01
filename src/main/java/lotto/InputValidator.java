package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidator {

    public static void checkNumericSingle(String s) {
        if (!s.matches("\\d+")) throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다");
    }

    public static void checkRange(int n) {
        if (n < 1 || n > 45) throw new IllegalArgumentException("[ERROR] 1~45 사이 숫자만 가능합니다");
    }

    public static void checkSize(List<Integer> list) {
        if (list.size() != 6) throw new IllegalArgumentException("[ERROR] 숫자는 6개여야 합니다");
    }

    public static void checkDuplicate(List<Integer> list) {
        Set<Integer> set = new HashSet<>(list);
        if (set.size() != list.size()) throw new IllegalArgumentException("[ERROR] 중복된 숫자가 있습니다");
    }
}
