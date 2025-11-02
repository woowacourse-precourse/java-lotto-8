package lotto.domain;

public class WinningLotto {
    private final Lotto winning;
    private final LottoNumber bonus;

    public WinningLotto(Lotto winning, LottoNumber bonus) {
        validateBonusNotInWinning(winning, bonus);
        this.winning = winning;
        this.bonus = bonus;
    }

    public Lotto getWinningLotto() {
        return winning;
    }

    public LottoNumber getBonus() {
        return bonus;
    }

    public Rank determineRank(Lotto lotto) {
        int matchCount = winning.countMatches(lotto);
        boolean matchBonus = lotto.contains(bonus);

        return Rank.valueOf(matchCount, matchBonus);
    }

    private void validateBonusNotInWinning(Lotto winningLotto, LottoNumber bonus) {
        if (winningLotto.getNumbers().contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
