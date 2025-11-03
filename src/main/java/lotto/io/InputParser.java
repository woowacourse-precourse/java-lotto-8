package lotto.io;

import java.util.ArrayList;
import java.util.List;
import lotto.util.Numbers;

public final class InputParser {
    public long parseBudget(String line) {
        String s = safe(line);
        long value = parsePositiveLong(s);
        if (value % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
        return value;
    }

    public List<Integer> parseMainNumbers(String line) {
        List<Integer> nums = parseCsvInts(line);
        if (nums.size() != 6 || !Numbers.inRangeAll(nums, 1, 45) || Numbers.hasDuplicateSortedCopy(nums)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복 없이 6개여야 합니다.");
        }
        return nums;
    }

    public int parseBonusNumber(String line) {
        int value = (int) parsePositiveLong(safe(line));
        if (!Numbers.inRange(value, 1, 45)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        return value;
    }

    private String safe(String s) {
        if (s == null) return "";
        return s.trim();
    }

    private long parsePositiveLong(String s) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
        try {
            long v = Long.parseLong(s);
            if (v <= 0) throw new IllegalArgumentException("[ERROR] 양의 정수를 입력해 주세요.");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
    }

    private List<Integer> parseCsvInts(String s) {
        String[] parts = safe(s).split(",");
        List<Integer> out = new ArrayList<>();
        for (String p : parts) {
            String t = p.trim();
            if (t.isEmpty()) continue;
            out.add(parseInt(t));
        }
        return out;
    }

    private int parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
    }
}
