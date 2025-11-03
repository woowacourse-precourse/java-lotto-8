package lotto.domain;

import java.util.Set;

/**
 * 검증로직 추가하기
 */
public class WinningNumbers {

    private final Set<Integer> mainNumbers;
    private final int bonusNumber;

    public WinningNumbers(Set<Integer> mainNumbers, int bonusNumber){
        this.mainNumbers = mainNumbers;
        this.bonusNumber = bonusNumber;
    }

    public static WinningNumbers create(Set<Integer> mainNumbers, int bonusNumber){
        return new WinningNumbers(mainNumbers, bonusNumber);
    }

    public LottoPrize matchedResult(Lotto lotto) {
        int matchCount = (int)lotto.getNumbers().stream()
            .filter(mainNumbers::contains)
            .count();

        return getResult(matchCount, lotto.getNumbers().contains(bonusNumber));
    }

    private LottoPrize getResult(int matchCount, boolean isMatchBonusNumber) {
        if (matchCount == 6) {
            return LottoPrize.FIRST;
        }
        if (matchCount == 5 && isMatchBonusNumber) {
            return LottoPrize.SECOND;
        }
        if (matchCount == 5) {
            return LottoPrize.THIRD;
        }
        if (matchCount == 4) {
            return LottoPrize.FOURTH;
        }
        if (matchCount == 3) {
            return LottoPrize.FIFTH;
        }
        return LottoPrize.NONE;
    }

}
