package lotto.Service;

import java.util.List;
import lotto.Enum.LOTTO;
import lotto.Enum.LOTTO_WIN;
import lotto.Lotto;

public class LottoCalculate {
    public long calculateTotalIncome(List<Integer> results) {
        long totalIncome = 0;
        int index = 0;

        for (Integer cnt : results) {
            totalIncome += cnt * LOTTO_WIN.LOTTO_PRICE.getValue(index);
            index++;
        }

        return totalIncome;
    }

    public double calculateIncomeRate(List<Lotto> lottoList, long totalIncome) {
        int amount = lottoList.size();
        int spentMoney = amount * LOTTO.LOTTO_PRICE.getValue();

        return (double) totalIncome / spentMoney * 100;
    }
}
