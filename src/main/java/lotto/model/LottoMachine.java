package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

import static lotto.model.Prize.*;

public class LottoMachine {
    public static int totalPrize = 0;
    public static ArrayList<Prize> prizeOfLotto = new ArrayList<>();

    public static Lotto generateLotto() {
        List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(lottoNumbers);
    }

    public static void updateStatistics(Prize prize) {
        if (prize == FIRST) totalPrize += 2000000000;

        if (prize == SECOND) totalPrize += 30000000;

        if (prize == THIRD) totalPrize += 1500000;

        if (prize == FOURTH) totalPrize += 50000;

        if (prize == FIFTH) totalPrize += 5000;

        prizeOfLotto.add(prize);
    }

    public static double calculateProfit(int payedMoney) {
        return (double)totalPrize / payedMoney * 100.0;
    }
}
