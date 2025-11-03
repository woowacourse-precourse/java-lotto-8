package lotto.model;

public class WinningLotto { //당첨 번호
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private final Lotto winningLotto;

    private final int bonusNumber;


    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validateDuplicateBonusNum(winningLotto,bonusNumber);
        validateRangeBonusNum(bonusNumber);
        //bonusNum 예외 처리 안해줘도 되나?(개수. 입력 안했을 때)
        this.winningLotto = winningLotto; //방어적 복사...?
        this.bonusNumber = bonusNumber;
    }

    private void validateRangeBonusNum(int bonusNumber) {
        if(bonusNumber<LOTTO_MIN||bonusNumber>LOTTO_MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이여야 합니다.");
        }
    }
    private void validateDuplicateBonusNum(Lotto winningLotto, int bonusNumber) {
        if(winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
        }
    }

    public Rank match(Lotto lotto) {
        int matchCount = lotto.countMatch(winningLotto);
        boolean bonusMatch = lotto.contains(bonusNumber);
        return Rank.of(matchCount,bonusMatch);
 
    }
}
