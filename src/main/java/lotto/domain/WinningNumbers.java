package lotto.domain;

public class WinningNumbers {
    private final Lotto sixWinNums;
    private final BonusNumber bonusNumber;

    public WinningNumbers(Lotto sixWinNums, BonusNumber bonusNumber) {
        this.sixWinNums = sixWinNums;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getSixWinNums() {
        return sixWinNums;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }
}
