package lotto.domain;

public class Draw {
    private final Lotto winnerlotto;
    public final BonusNumber bonusNumber;

    public Draw(Lotto winnerlotto, BonusNumber bonusNumber) {
        validate(winnerlotto, bonusNumber);
        this.winnerlotto = winnerlotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winnerlotto, BonusNumber bonusNumber) {
        if (winnerlotto.getNumbers().contains(bonusNumber.getBonusNumber())){
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호와 중복되지 않아야 합니다.");
        }
    }
}
