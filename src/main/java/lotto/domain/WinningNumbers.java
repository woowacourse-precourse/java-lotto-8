package lotto.domain;

import java.util.*;
public class WinningNumbers {
    private final Set<Integer> mains; // 당첨 6개
    private final int bonus;


    public WinningNumbers(String csv, String bonusRaw) {
        this.mains = parseCsv(csv);
        this.bonus = parseInt(bonusRaw);
        validateNoOverlapAndRange();
    }


    private Set<Integer> parseCsv(String csv) {
        if (csv == null || csv.isBlank()) throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력하세요.");
        String[] parts = csv.split(",");
        if (parts.length != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        Set<Integer> set = new HashSet<>();
        for (String p : parts) set.add(parseInt(p));
        if (set.size() != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        set.forEach(this::validateRange);
        return Collections.unmodifiableSet(set);
    }


    private int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); }
        catch (Exception e) { throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다."); }
    }


    private void validateRange(int n) {
        if (n < 1 || n > 45) throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
    }


    private void validateNoOverlapAndRange() {
        if (mains.contains(bonus)) throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        validateRange(bonus);
    }


    public Set<Integer> mains() { return mains; }
    public int bonus() { return bonus; }
}