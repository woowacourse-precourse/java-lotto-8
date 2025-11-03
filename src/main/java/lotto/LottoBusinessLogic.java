package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoBusinessLogic {

    private static final int PURCHASE_UNIT = 1000;
    private static final int MATCH_THREE_PRIZE = 5000;
    private static final int MATCH_FOUR_PRIZE = 50000;
    private static final int MATCH_FIVE_PRIZE = 1500000;
    private static final int MATCH_FIVE_BONUS_PRIZE = 30000000;
    private static final int MATCH_SIX_PRIZE = 2000000000;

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
        return purchaseAmount / PURCHASE_UNIT;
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
        double totalPrize = 0;

        for (LottoResult result : lottoResults) {
            if (result.matchCount == 3) totalPrize += MATCH_THREE_PRIZE;
            else if (result.matchCount == 4) totalPrize += MATCH_FOUR_PRIZE;
            else if (result.matchCount == 5 && result.bonus) totalPrize += MATCH_FIVE_BONUS_PRIZE;
            else if (result.matchCount == 5) totalPrize += MATCH_FIVE_PRIZE;
            else if (result.matchCount == 6) totalPrize += MATCH_SIX_PRIZE;
        }

        double rate = (totalPrize / purchaseAmount) * 100;
        return Math.round(rate * 10) / 10.0;
    }
}
