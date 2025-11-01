package lotto.model;

public class WinLottoNumber {
    private final Lotto lotto;
    private int bonusNumber;

    public WinLottoNumber(Lotto lotto, int bonusNumber) {
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getLotto() {
        return this.lotto;
    }

    public int getBonusNumber() {
        return this.bonusNumber;
    }
}
