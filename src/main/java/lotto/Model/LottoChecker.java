package lotto.Model;

import java.util.List;

import static java.lang.Integer.max;

public class LottoChecker {

    private static final int LOTTO_NUMBER_COUNT = 6; // 로또 번호 개수.

    public void compareBetweenLottoNumbersAndWinningNumbers(Lottos lottos, WinningNumber winningNumber, BonusNumber bonusNumber, LottoResult lottoResult){

        for (Lotto lotto : lottos.getLottos()){
            int matchCount = countMatchedNumbers(lotto, winningNumber);
            boolean bonusMatch = isBonusMatched(lotto, bonusNumber);

            setPrize(lottoResult, matchCount, bonusMatch);
        }

    }

    private int countMatchedNumbers(Lotto lotto, WinningNumber winningNumber){

        int matchCount = 0;

        for (int i=0; i<LOTTO_NUMBER_COUNT; i++){
            List<Integer> lottoNumbers = lotto.getNumbers();
            List<Integer> winningNumbers = winningNumber.getWinningNumbers();

            if (lottoNumbers.contains(winningNumbers.get(i))){
                matchCount++;
            }
        }

        return matchCount;

    }

    private boolean isBonusMatched(Lotto lotto, BonusNumber bonusNumber){

        List<Integer> lottoNumbers = lotto.getNumbers();
        int bonus = bonusNumber.getBonusNumber();

        for (int i=0; i<LOTTO_NUMBER_COUNT; i++){
            if (lottoNumbers.contains(bonus)){
                return true;
            }
        }

        return false;

    }

    private void setPrize(LottoResult lottoResult, int matchCount, boolean bonusMatch){
        if (matchCount == 6){
            lottoResult.setFirstPrize();
        } else if (matchCount == 5 && bonusMatch){
            lottoResult.setSecondPrize();
        } else if (matchCount == 5){
            lottoResult.setThirdPrize();
        } else if (matchCount == 4){
            lottoResult.setFourthPrize();
        } else if (matchCount == 3){
            lottoResult.setFifthPrize();
        }
    }

}
