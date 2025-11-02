package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.LottoResult;
import lotto.domain.LottoRank;
public class LottoService {

    static final int LOTTO_PRICE = 1000;

    public static int calculateLottoCount(int money){
        return money / LOTTO_PRICE;
    }

    public static Lotto generateLottoNumbers(){
        return new Lotto(new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
    }

    public static List<Lotto> generateLottoNumbers(int lottoCount){
        List<Lotto> lottoList = new ArrayList<>();
        for(int i = 0; i < lottoCount; i++){
            lottoList.add(generateLottoNumbers());
        }
        return lottoList;
    }

    public static LottoResult evaluate(List<Lotto> tickets, List<Integer> winningNumbers, int bonusNumber) {
        LottoResult result = new LottoResult();
        for (Lotto ticket : tickets) {
            int match = (int) ticket.getNumbers().stream().filter(winningNumbers::contains).count();
            boolean bonus = ticket.getNumbers().contains(bonusNumber);
            LottoRank rank = LottoRank.of(match, bonus);
            result.add(rank);
        }
        return result;
    }

    public static double calculateProfit(LottoResult result, int money){
        double rawProfit = (double) result.totalPrize() / money * 100;
        return Math.round(rawProfit * 100.0) / 100.0;
    }
}