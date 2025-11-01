package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

import static lotto.WinningNumberInputFormatUtil.*;

public class LottoSellingMachine {

    public static List<Lotto> sell(String moneyAmount) {
        if (AmountInputFormatUtil.checkValidation(moneyAmount)) {
            int lottoCount = LottoPurchaseCalculator.calculate(moneyAmount);
            return createLotto(lottoCount);
        }
        return null;
    }

    private static List<Lotto> createLotto(int lottoCount) {
        List<Lotto> buyLotto = new ArrayList<>();
        for (int i=0; i<lottoCount; i++) {
            List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(MIN_THRESHOLD, MAX_THRESHOLD, LOTTO_NUMBER_SIZE);
            List<Integer> lottoNumbers = new ArrayList<>(randomNumbers);
            Lotto lotto = new Lotto(lottoNumbers);
            buyLotto.add(lotto);
        }
        return buyLotto;
    }
}
