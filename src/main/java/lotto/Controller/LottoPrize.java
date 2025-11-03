package lotto.Controller;

import lotto.Lotto;
import lotto.LottoNumber;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.Controller.PrintController.printDraw;


public class LottoPrize {
    private static int Bonus = LottoNumber.getBonusNumber();
    private static int[][] LottoNumbers = LottoNumber.getPickUpNumbers();
    private static int[] prizes = new int[5];

    public static void lottoDraw(Lotto lotto) {
        for (int row = 0; row < LottoNumbers.length; row++) {
            DrawPrize(lotto, row);
        }
        printDraw(prizes);
    }

    private static void DrawPrize(Lotto lotto, int row) {
        List<Integer> lottoNumbersList = new ArrayList<>();
        int[] lottoRow = LottoNumbers[row];
        for (int col = 0; col < lottoRow.length; col++) {
            lottoNumbersList.add(lottoRow[col]);
        }
        lottoNumbersList.addAll(lotto.getNumbers());
        int before = lottoNumbersList.size();
        Set<Integer> setList = new HashSet<>(lottoNumbersList);
        int after = setList.size();
        setGrade(before-after, lottoNumbersList, BonusSet(lottoRow));
    }

    private static void setGrade(int grade, List<Integer> lottoNumbersList, boolean BonusPint) {
        if (grade == 3){
            prizes[0] += 1;
        }
        if (grade == 4){
            prizes[1] += 1;
        }
        if (grade == 5 && !BonusPint) {
            prizes[2] += 1;
        }
        if (grade == 5 && BonusPint) {
            prizes[3] += 1;
        }
        if (grade == 6){
            prizes[4] += 1;
        }
    }

    private static boolean BonusSet(int[] lottoRow) {
        for (int i : lottoRow) {
            if (i == Bonus) {
                return true;
            }
        }
        return false;
    }
}
