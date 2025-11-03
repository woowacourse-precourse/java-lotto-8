package lotto.domain;

import lotto.Lotto;

public class WinningNumbers {
    private final Lotto baseNumbers;
    private final int bonusNumber;

    private WinningNumbers(Lotto base, int bonus) {

        this.baseNumbers = base;
        this.bonusNumber = bonus;
    }

    public static WinningNumbers of(Lotto base, int bonus) {
        validateBonusNumber(bonus);
        validateDuplicates(base, bonus);
        return new WinningNumbers(base, bonus);
    }

    private static void validateBonusNumber(int bonus) {
        if (bonus < LottoPolicy.MIN_NUMBER || LottoPolicy.MAX_NUMBER < bonus) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateDuplicates(Lotto base, int bonus) {
        if (base.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 기본 당첨 번호와 중복되지 않게 해주세요.");
        }
    }

    public WinningRules checkWin(Lotto issuedLotto) {
        int matchCount = baseNumbers.countMatchesWith(issuedLotto);
        boolean bonusMatch = issuedLotto.contains(bonusNumber);

        return WinningRules.valueOf(matchCount, bonusMatch);
    }
    
}
