package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    private final Set<Integer> winningNum;
    private final int bonusNum;

    private WinningNumbers(Set<Integer> winningNum, int bonusNum) {
        this.winningNum = winningNum;
        this.bonusNum = bonusNum;
    }

    public static WinningNumbers create(List<Integer> numbers, int bonus) {
        validateWinning(numbers);
        validateRange(bonus);

        Set<Integer> winningNum = new HashSet<>(numbers);

        if (winningNum.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이의 숫자이며, 앞의 당첨 번호와 중복되지 않아야 합니다.");
        }
        return new WinningNumbers(winningNum, bonus);
    }

    private static void validateWinning(List<Integer> numbers) {
        if (numbers==null || numbers.size()!=6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이의 숫자 6개를 쉼표로 구분하여 입력해야 합니다.");
        }

        Set<Integer> winningNum = new HashSet<>();
        for(int n : numbers) {
            validateRange(n);
            if(!winningNum.add(n)) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이의 중복되지 않은 숫자 6개를 골라야합니다.");
            }
        }
    }

    private static void validateRange(int num) {
        if(num<1 || num>45) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이의 숫자를 골라야합니다.");
        }
    }


    public int matchCount(Lotto lotto) {
        int count = 0;
        for(int n : lotto.numbers()) {
            if(winningNum.contains(n))
                count++;
        }
        return count;
    }

    public boolean bonusMatched(Lotto lotto) {
        for (int n : lotto.numbers()) {
            if(n==bonusNum)
                return true;
        }
        return false;
    }
}
