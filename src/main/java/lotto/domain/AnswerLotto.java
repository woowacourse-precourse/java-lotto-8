package lotto.domain;

public class AnswerLotto {
    private final Lotto numbers;
    private final int bonusNumber;

    public AnswerLotto(Lotto numbers, int bonusNumber) {
        validate(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank calculateRank(Lotto userLotto) {
        long matchCount = userLotto.getNumbers().stream()
                .filter(numbers::contains)
                .count();
        boolean matchBonus = userLotto.contains(bonusNumber);
        return Rank.valueOf((int) matchCount, matchBonus);
    }

    private void validate(Lotto lotto, int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }

        if (lotto.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
