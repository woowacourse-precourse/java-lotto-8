package lotto.domain;

import java.util.List;

public class WinningCombination {
    private static final String ERROR_BONUS_NUMBER_DUPLICATE = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private final Lotto winningNumber;
    private final LottoNumber bonusNumber;

    private WinningCombination(Lotto winningNumber, LottoNumber bonusNumber) {
        validateBonusNumber(winningNumber, bonusNumber);
        this.winningNumber = winningNumber;
        this.bonusNumber = bonusNumber;
    }

    public static WinningCombination of(Lotto winningNumber, LottoNumber bonusNumber) {
        return new WinningCombination(winningNumber, bonusNumber);
    }

    public int countMatches(List<LottoNumber> numbers) {
        return (int) numbers.stream()
                .filter(number -> winningNumber.getNumbers().contains(number))
                .count();
    }

    public boolean isBonusMatched(List<LottoNumber> numbers) {
        return numbers.contains(bonusNumber);
    }

    private void validateBonusNumber(Lotto winningNumber, LottoNumber bonusNumber) {
        List<LottoNumber> lottoNumbers = winningNumber.getNumbers();

        if (lottoNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_BONUS_NUMBER_DUPLICATE);
        }
    }
}
