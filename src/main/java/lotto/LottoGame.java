package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.validator.BusinessLogicValueValidator;

public class LottoGame {
    public void run() {
        LottoGameUI lottoGameUI = new LottoGameUI();
        int purchaseAmount = lottoGameUI.readPurchaseAmount();
        int numOfLottoes = caculatePurchaseNum(purchaseAmount);
        List<Lotto> lottoes = issueLottoes(numOfLottoes);
        lottoGameUI.printOutLottoes(numOfLottoes, lottoes);

        List<Integer> winningNumbers = lottoGameUI.readWinningNumbers();
        for (Lotto lotto : lottoes) {

        }
        readBonusNumber();
    }









    public List<Lotto> issueLottoes(int numOfLottoes) {
        List<Lotto> lottoes = new ArrayList<>();
        for (int i = 0; i < numOfLottoes; i++) {
            try {
                Lotto lotto = Lotto.issue();
                lottoes.add(lotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return lottoes;
    }

    public int caculatePurchaseNum(int purchaseAmount) {
        return purchaseAmount / 1000;
    }


}
