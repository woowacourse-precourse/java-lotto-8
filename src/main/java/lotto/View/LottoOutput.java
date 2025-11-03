package lotto.View;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;

public class LottoOutput {
    private DecimalFormat df = new DecimalFormat("0.##");
    public void printAmount(int amount) {
        System.out.println(amount+"개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottoList) {
        for (Lotto lotto : lottoList) {
            System.out.print("[");
            String lottoNums = getLottoNums(lotto);
            System.out.print(lottoNums);
            System.out.print("]\n");
        }
    }

    public void printWinners(List<Integer> results) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - "+results.get(4)+"개");
        System.out.println("4개 일치 (50,000원) - "+results.get(3)+"개");
        System.out.println("5개 일치 (1,500,000원) - "+results.get(2)+"개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - "+results.get(1)+"개");
        System.out.println("6개 일치 (2,000,000,000원) - "+results.get(0)+"개");
    }

    public void printIncomeRate(double result) {
        String formattedRate = df.format(result);
        System.out.println("총 수익률은 " + formattedRate + "%입니다.");
    }

    private String getLottoNums(Lotto lotto) {
        List<Integer> nums = lotto.getNumbers();

        List<String> output = new ArrayList<>();
        for (int num : nums) {
            output.add(Integer.toString(num));
        }

        return String.join(", ", output);
    }
}
