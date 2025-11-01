package lotto.domain;

import java.util.List;

public class BonusNumber {
    private final LottoNumber bonusNumber;

    private BonusNumber(LottoNumber bonusNumber, WinningNumber winningNumber) {
        validateUnique(bonusNumber, winningNumber);
        this.bonusNumber = bonusNumber;
    }

    public static BonusNumber from(String input, WinningNumber winningNumber) {
        try {
            LottoNumber bonusNumber = LottoNumber.from(Integer.parseInt(input));
            return new BonusNumber(bonusNumber, winningNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다.", e);
        }
    }

    private void validateUnique(LottoNumber bonusNumber, WinningNumber winningNumber) {
        if (winningNumber.contains(bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public boolean isBonusMatched(List<LottoNumber> numbers) {
        return numbers.contains(bonusNumber);
    }
}
