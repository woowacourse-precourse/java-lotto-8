package lotto.controller;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.model.Lotto;
import lotto.model.LottoConfig;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    public void run() {
        int amount = InputView.getAmount();
        int lottoCount = getLottoCount(amount);

        List<Lotto> lottoList = issueLotto(lottoCount);
        OutputView.printLottoInfo(lottoList);

        List<Integer> winningNumbers = InputView.getWinningNumbers();
        int bonusNumber = InputView.getBonusNumber(winningNumbers);

        int[] rankCount = checkRank(lottoList, winningNumbers, bonusNumber);
        OutputView.print(rankCount);
        OutputView.calculate(amount, rankCount);
    }

    private static int getLottoCount(int amount) {
        return amount/ LottoConfig.DEFAULT.getPrice();
    }

    private static List<Lotto> issueLotto(int count) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottoList.add(new Lotto(Randoms.pickUniqueNumbersInRange(LottoConfig.DEFAULT.getRangeStart(), LottoConfig.DEFAULT.getRangeEnd(), LottoConfig.DEFAULT.getSize())));
        }
        return lottoList;
    }

    static int[] checkRank(List<Lotto> lottoList, List<Integer> winningNumbers, int bonusNumber) {
        int[] rankCount = new int[6];
        for (Lotto lotto : lottoList) {
            int matchCount = lotto.compare(winningNumbers);
            boolean bonus = lotto.containBonusNumber(bonusNumber);
            rankCount[LottoConfig.DEFAULT.rank(matchCount, bonus)]++;
        }
        return rankCount;
    }

}
