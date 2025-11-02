package lotto;


import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class WinningNumbers {
    private final Set<Integer> normals;
    private final int bonus;


    public WinningNumbers(List<Integer> normals, int bonus) {
        LottoValidator.validateSixNumbers(normals);
        Set<Integer> set = new HashSet<>(normals);
        if (set.size() != 6) {
            throw new IllegalArgumentException("당첨 번호는 중복될 수 없습니다.");
        }
        for (Integer n : normals) {
            LottoValidator.validateRange(n);
        }
        if (set.contains(bonus)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        LottoValidator.validateRange(bonus);
        this.normals = set;
        this.bonus = bonus;
    }


    public int bonus() {
        return bonus;
    }

    public Set<Integer> normals() {
        return normals;
    }
}