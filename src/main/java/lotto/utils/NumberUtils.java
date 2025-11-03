package lotto.utils;

import java.util.List;

public final class NumberUtils {
    private NumberUtils() {}

    public static List<Integer> sort(List<Integer> numbers) {
        return numbers.stream().sorted().toList(); //원본 리스트 변화 없음
    }
}
