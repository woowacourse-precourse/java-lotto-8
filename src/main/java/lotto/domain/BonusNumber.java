package lotto.domain;

public class BonusNumber {
    private final int number;

    public BonusNumber(int number, Lotto winningNumbers) {
        validateDuplicate(number, winningNumbers);
        validateRange(number);
        this.number = number;
    }

    private void validateDuplicate(int number, Lotto winningNumbers) {
        if (winningNumbers.getNumbers().contains(number)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private void validateRange(int number) {
        if (number < LottoRule.LOTTO_START_NUM || number > LottoRule.LOTTO_END_NUM) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public int getNumber() {
        return number;
    }
}
