package lotto.util;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.WinningLotto;

public class LottoUtil {
    public static double calculateRateOfReturn(List<Lotto> lottos, WinningLotto winningLotto) {
        int sumOfReturn = 0;

        for (Lotto lotto : lottos) {
            sumOfReturn += lotto.calculateReturn(winningLotto);
        }
        return Math.round((sumOfReturn / lottos.size()) * 10) / 100.0;
    }
}
