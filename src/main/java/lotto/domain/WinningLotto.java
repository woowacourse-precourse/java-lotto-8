package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumber;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumber, String bonusNumber) {
        this.winningNumber = winningNumber;
        this.bonusNumber = parseBonusNumber(bonusNumber);
    }

    private int parseBonusNumber(String bonusNumber) {
        Lotto.validateNumberFormat(bonusNumber);
        int parsedBonusNumber = Integer.parseInt(bonusNumber.trim());
        validateBonusNumber(parsedBonusNumber);
        
        return parsedBonusNumber;
    }

    private void validateBonusNumber(int BonusNumber) {
        Lotto.validateRange(BonusNumber);
        if (winningNumber.getNumbers().contains(BonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
        }
    }

    public LottoRank calculateRank(Lotto purchasedLotto) {
        int matchCount = purchasedLotto.countMatchingNumbers(this.winningNumber);
        boolean hasBonusNumber = purchasedLotto.contains(this.bonusNumber);

        return LottoRank.valueOf(matchCount, hasBonusNumber);
    }


    public Lotto getWinningNumber() {
        return winningNumber;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

}
