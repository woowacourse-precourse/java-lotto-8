package lotto.model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public final class WinningNumbers {
    private final Set<Integer> mains;
    private final int bonus;

    private WinningNumbers(Set<Integer> mains, int bonus) {
        this.mains = mains;
        this.bonus = bonus;
    }

    public static WinningNumbers of(String csv, String bonusRaw) {
        Set<Integer> mains = parseCsv(csv);
        if (mains.size() != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        int bonus = parseInt(bonusRaw);
        validateRange(bonus);
        if (mains.contains(bonus)) throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        return new WinningNumbers(mains, bonus);
    }

    private static Set<Integer> parseCsv(String csv) {
        if (csv == null) throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력해 주세요.");
        String[] tokens = csv.split(",");
        if (tokens.length != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표(,)로 구분된 6개여야 합니다.");
        Set<Integer> set = Arrays.stream(tokens)
                .map(String::trim)
                .map(WinningNumbers::parseInt)
                .collect(Collectors.toCollection(HashSet::new));
        if (set.size() != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        for (int n : set) validateRange(n);
        return set;
    }

    private static int parseInt(String s) {
        if (s == null) throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        String t = s.trim();
        if (!t.matches("-?\\d+")) throw new IllegalArgumentException("[ERROR] 정수를 입력해 주세요.");
        return Integer.parseInt(t);
    }

    private static void validateRange(int n) {
        if (n < 1 || n > 45) throw new IllegalArgumentException("[ERROR] 번호는 1~45 사이여야 합니다.");
    }

    public int matchCount(Lotto ticket) {
        return (int) ticket.numbers().stream().filter(mains::contains).count();
    }

    public boolean bonusHit(Lotto ticket) {
        return ticket.numbers().contains(bonus);
    }
}

