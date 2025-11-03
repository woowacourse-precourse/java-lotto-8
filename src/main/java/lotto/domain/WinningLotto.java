package lotto.domain;

import static lotto.constant.Message.Error.WinningLotto.DUPLICATE_BONUS_NUMBER;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final LottoNumber bonusNumber;

    public WinningLotto(Lotto winningNumbers, LottoNumber bonusNumber) {
        validateDuplicate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplicate(Lotto winningNumbers, LottoNumber bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER);
        }
    }

    public MatchResult match(Lotto userLotto) {
        int matchCount = userLotto.getMatchCount(winningNumbers);
        boolean bonusMatch = userLotto.contains(bonusNumber);
        return new MatchResult(matchCount, bonusMatch);
    }

    public record MatchResult(int matchCount, boolean bonusMatch) {
    }
}
