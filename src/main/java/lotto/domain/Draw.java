package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import javax.sound.midi.Track;

public class Draw {
    private final Lotto winnerlotto;
    public final BonusNumber bonusNumber;

    public Draw(Lotto winnerlotto, BonusNumber bonusNumber) {
        validateDuplicate(winnerlotto, bonusNumber);
        this.winnerlotto = winnerlotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplicate(Lotto winnerlotto, BonusNumber bonusNumber) {
        if (winnerlotto.contains(bonusNumber.getBonusNumber())) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호와 중복되지 않아야 합니다.");
        }
    }

    public Rank correctLotto(Lotto lotto) {
        int matchCount = (int) lotto.getMatchCount(winnerlotto);
        boolean isBonusNumberMatched = lotto.contains(bonusNumber.getBonusNumber());

        return Rank.of(matchCount, isBonusNumberMatched);
    }
}
