package lotto.domain;

import lotto.Lotto;

public class WinningLotto {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        // 보너스 번호는 1~45 범위 검증이 InputValidator에서 이미 완료됨.
        // 여기서는 당첨 번호와의 중복만 한 번 더 확인합니다.
        validateBonusNumber(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto lotto, int bonusNumber) {
        if (lotto.containsNumber(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    // (향후 통계 계산에 사용될 메서드들)
    public Rank calculateRank(Lotto userLotto) {
        int matchCount = calculateMatchCount(userLotto);
        boolean bonusMatch = userLotto.containsNumber(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }

    private int calculateMatchCount(Lotto userLotto) {
        return (int) winningLotto.getSortedNumbers().stream()
                .filter(userLotto::containsNumber)
                .count();
    }
}