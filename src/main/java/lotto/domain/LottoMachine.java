package lotto.domain;

import lotto.exception.ExceptionMessage;

public class LottoMachine {

    private final Lotto winningLotto;
    private final int bonusNumber;

    public LottoMachine(Lotto winningLotto, int bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, int bonusNumber) {
        validateBonusNumberRange(bonusNumber);
        validateUniqueNumbers(winningLotto, bonusNumber);
    }

    private void validateBonusNumberRange(int bonusNumber) {
        if (isOutOfRange(bonusNumber)) {
            throw new IllegalArgumentException(ExceptionMessage.NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    private boolean isOutOfRange(Integer number) {
        return number < Lotto.MIN_NUMBER || number > Lotto.MAX_NUMBER;
    }

    private void validateUniqueNumbers(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ExceptionMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public RankStatistics draw(Lottos lottos) {
        RankStatistics rankStatistics = new RankStatistics();
        saveRank(lottos, rankStatistics);
        return rankStatistics;
    }

    private void saveRank(Lottos lottos, RankStatistics statistics) {
        for (Lotto lotto : lottos.getLottos()) {
            int matchingCount = lotto.findMatchingCount(winningLotto);
            boolean hasBonusNumber = lotto.contains(bonusNumber);
            Rank rank = Rank.findRank(matchingCount, hasBonusNumber);
            statistics.add(rank);
        }
    }
}
