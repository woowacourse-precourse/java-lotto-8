package lotto;

import java.util.List;

/**
 * 당첨 번호를 관리하는 클래스
 */
public class WinningNumbers {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    /**
     * 로또와 당첨 번호를 비교하여 등수를 반환한다.
     *
     * @param lotto 비교할 로또
     * @return 당첨 등수
     */
    public LottoRank match(Lotto lotto) {
        int matchCount = countMatch(lotto);
        boolean matchBonus = false;
        if (matchCount == 5) {
            matchBonus = checkBonusMatch(lotto);
        }
        return LottoRank.valueOf(matchCount, matchBonus);
    }

    private int countMatch(Lotto lotto) {
        int count = 0;
        for (int number : lotto.getNumbers()) {
            if (numbers.contains(number)) {
                count++;
            }
        }
        return count;
    }

    private boolean checkBonusMatch(Lotto lotto) {
        return lotto.getNumbers().contains(bonusNumber);
    }
}
