package lotto.domain;

public class WinnerNumber {
    private final Lotto winnerNumbers;
    private final LottoNumber bonusNumber;

    public WinnerNumber(Lotto winnerNumbers, LottoNumber bonusNumber) {
        this.winnerNumbers = winnerNumbers;
        this.bonusNumber = bonusNumber;
    }
}
