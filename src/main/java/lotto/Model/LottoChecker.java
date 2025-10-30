package lotto.Model;

import static java.lang.Integer.max;

public class LottoChecker {

    private static final LottoResult lottoResult = new LottoResult();

    public static void compareBetweenLottoNumbersAndWinningNumbers(Lottos lottos, WinningNumber winningNumber){

        for (Lotto lotto : lottos.getLottos()){
            int matchCount = 0;
            boolean bonusMatch = false;

            // 6 하드코딩 수정.
            for (int i=0; i<6; i++){
                if (lotto.getNumbers().contains(winningNumber.getWinningNumbers().get(i))){
                    matchCount++;
                }
                if (lotto.getNumbers().contains(winningNumber.getBonusNumber())){
                    bonusMatch = true;
                }
            }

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

}
