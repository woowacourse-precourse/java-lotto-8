package lotto.domain;

import java.util.List;

public class WinningLotto {

    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningLotto = new Lotto(winningNumbers);

        validateBonusNumberRange(bonusNumber);
        validateBonusNumberDuplicate(winningNumbers, bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public Rank checkWinning(Lotto userLotto) {
        int lottoMatchCount = lottoMatchCount(userLotto);

        boolean bonusNumberMatch = isBonusNumberMatch(userLotto);

        return Rank.valueOf(lottoMatchCount, bonusNumberMatch);
    }

    private void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다");
        }
    }

    private void validateBonusNumberDuplicate(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다");
        }
    }

    private int lottoMatchCount(Lotto userLotto) {
        List<Integer> userNumbers = userLotto.getNumbers();
        List<Integer> winningNumbers = this.winningLotto.getNumbers();

        return (int) userNumbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }

    private boolean isBonusNumberMatch(Lotto userLotto) {
        return userLotto.getNumbers().contains(bonusNumber);
    }
}
