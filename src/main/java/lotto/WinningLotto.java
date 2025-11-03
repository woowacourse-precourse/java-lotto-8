package lotto;

import java.util.List;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = new Lotto(winningNumbers);
        validateBonusNumber(bonusNumber);
        validateBonusDuplicate(winningNumbers, bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    //구매자의 로또가 몇 등인지 결정하는 함수
    public LottoResult determineRank(Lotto purchaserLotto) {
        int matchCount = purchaserLotto.countMatches(winningNumbers.getNumbers());
        boolean hasBonus = purchaserLotto.hasNumber(bonusNumber);

        return LottoResult.findResult(matchCount, hasBonus);
    }

    //----------------- 보너스 번호 유효성 검사 함수 -----------------
    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateBonusDuplicate(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

}