package lotto.domain;

import java.util.List;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningNumbers, int bonusNumber) {
        // 1. 보너스 번호 범위 검증
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }

        // 2. 보너스 번호가 당첨 번호와 중복되는지 검증
        if (winningNumbers.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Rank calculateRank(Lotto lotto) {
        List<Integer> userNumbers = lotto.getNumbers();
        List<Integer> winningNumList = winningNumbers.getNumbers();

        // 1. 일치하는 번호 개수 계산
        int matchCount = (int) userNumbers.stream()
                .filter(winningNumList::contains)
                .count();

        // 2. 보너스 번호 일치 여부 계산
        boolean bonusMatch = userNumbers.contains(bonusNumber);

        // 3. Rank Enum을 통해 등수 반환
        return Rank.valueOf(matchCount, bonusMatch);
    }

    // --- Getter 메서드 ---
    public Lotto getWinningNumbers() {
        return winningNumbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}