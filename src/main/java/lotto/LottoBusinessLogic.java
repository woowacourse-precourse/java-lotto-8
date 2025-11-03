package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoBusinessLogic {
    public LottoResult match(Lotto lotto, int bonusNumber, List<Integer> winningNumbers) {
        LottoResult lottoResult = new LottoResult();
        List<Integer> numbers = lotto.getNumbers();
        for (int lottoNumber : numbers) {
            matchBonusNumber(bonusNumber, lottoNumber, lottoResult);
            matchWinningNumber(winningNumbers, lottoNumber, lottoResult);
        }
        return lottoResult;
    }

    public void matchWinningNumber(List<Integer> winningNumbers, int lottoNumber, LottoResult lottoResult) {
        for (int winningNumber : winningNumbers) {
            if (winningNumber == lottoNumber) {
                lottoResult.addMatchCount();
            }
        }
    }

    public void matchBonusNumber(int bonusNumber, int lottoNumber, LottoResult lottoResult) {
        if (lottoNumber == bonusNumber) {
            lottoResult.bonusMatched();
        }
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

    public List<LottoResult> match(List<Lotto> lottoes, LottoBusinessLogic lottoBusinessLogic, int bonusNumber,
                              List<Integer> winningNumbers) {
        List<LottoResult> lottoResults = new ArrayList<>();
        for (Lotto lotto : lottoes) {
            LottoResult lottoresult = this.match(lotto, bonusNumber, winningNumbers);
            lottoResults.add(lottoresult);
        }
        return lottoResults;
    }

    public double calculateInvestRate(List<LottoResult> lottoResults, int purchaseAmount) {
        int[] prizeMoney = {5000, 50000, 1500000, 3000000, 2000000000};
        double totalPrize = 0;

        for (LottoResult result : lottoResults) {
            if (result.matchCount == 3) totalPrize += prizeMoney[0];
            else if (result.matchCount == 4) totalPrize += prizeMoney[1];
            else if (result.matchCount == 5 && result.bonus) totalPrize += prizeMoney[3];
            else if (result.matchCount == 5) totalPrize += prizeMoney[2];
            else if (result.matchCount == 6) totalPrize += prizeMoney[4];
        }

        double rate = (totalPrize / purchaseAmount) * 100;
        return Math.round(rate * 10) / 10.0;
    }
}
