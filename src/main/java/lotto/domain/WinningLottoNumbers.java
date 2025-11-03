package lotto.domain;

public class WinningLottoNumbers {

    private final Lotto winningLotto;
    private final LottoBall bonusBall;

    public WinningLottoNumbers(Lotto winningLotto, LottoBall bonusBall) {
        validateBonusNotInLotto(winningLotto, bonusBall);
        this.winningLotto = winningLotto;
        this.bonusBall = bonusBall;
    }

    private void validateBonusNotInLotto(Lotto winningLotto, LottoBall bonusBall) {
        if (winningLotto.contains(bonusBall)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복으로 사용할 수 없습니다.");
        }
    }
}
