package lotto.domain;

/**
 * 당첨 결과 판정 로직을 담당한다.
 * 구매한 로또와 당첨번호를 비교해서 등수를 결정한다.
 */
public class LottoResult {

    /**
     * 구매한 로또와 당첨 번호를 비교하여 등수를 판정한다.
     *
     * @param lotto          구매한 로또
     * @param winningNumbers 당첨 번호
     * @return 판정된 등수
     */
    public static Rank calculateRank(Lotto lotto, LottoWinningNumbers winningNumbers) {
        int matchCount = winningNumbers.countMatchingNumbers(lotto);
        boolean hasBonusMatch = lotto.hasNumber(winningNumbers.getBonusNumber());
        return Rank.of(matchCount, hasBonusMatch);
    }
}
