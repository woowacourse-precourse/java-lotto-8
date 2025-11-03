package lotto.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Numbers {
    private Numbers(){}

    public static boolean inRange(int v, int min, int max) {
        return v >= min && v <= max;
    }

    public static boolean inRangeAll(List<Integer> list, int min, int max) {
        for (int v : list) {
            if (!inRange(v, min, max)) return false;
        }
        return true;
    }

    public static boolean hasDuplicateSorted(List<Integer> sorted) {
        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i - 1).equals(sorted.get(i))) return true;
        }
        return false;
    }

    public static boolean hasDuplicateSortedCopy(List<Integer> raw) {
        List<Integer> copy = new ArrayList<>(raw);
        Collections.sort(copy);
        return hasDuplicateSorted(copy);
    }
}
