package service;

import camp.nextstep.edu.missionutils.Console;
import constant.ErrorConstant;
import constant.MessageConstant;
import java.util.HashMap;
import java.util.Set;
import lotto.Lotto;
import lotto.LottoRank;

public class ConsoleService {
    public void requestPurchaseAmount() {
        System.out.println(MessageConstant.REQUEST_PURCHASE_AMOUNT);
    }

    public String readLine() {
        return Console.readLine();
    }

    public void printError(String message) {
        System.out.println(ErrorConstant.HEADER + message);
    }

    public void printLottos(Set<Lotto> lottos) {
        System.out.printf(MessageConstant.BUY_LOG, lottos.size());
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void requestAnswerNumbers() {
        System.out.println(MessageConstant.REQUEST_ANSWER_NUMBER);
    }

    public void requestBonusNumber() {
        System.out.println(MessageConstant.REQUEST_BONUS_NUMBER);
    }

    public void printTotalYield(float yield) {
//        System.out.print(MessageConstant.FORMAT_YIELD_RESULT_FRONT);
//        System.out.printf(MessageConstant.FORMAT_YIELD_RESULT_MIDDLE, yield);
//        System.out.println(MessageConstant.FORMAT_YIELD_RESULT_BACK);
        System.out.printf(MessageConstant.FORMAT_YIELD_RESULT, yield);
    }

    public void printLottoStatisticHeader() {
        System.out.println(MessageConstant.LOTTO_STAT_HEADER);
    }

    public void printLottoStatistic(HashMap<LottoRank, Integer> rankCounts) {
        for (LottoRank lottoRank : LottoRank.values()) {
            if (lottoRank == null) {
                continue;
            }
            System.out.printf(MessageConstant.FORMAT_LOTTO_STATISTIC_HEADER, lottoRank.getTotalCorrectNumbers());
            if (lottoRank == LottoRank.SECOND) {
                System.out.print(MessageConstant.FORMAT_LOTTO_STATISTIC_BONUS_BALL);
            }
            System.out.printf(MessageConstant.FORMAT_LOTTO_STATISTIC_TAIL, lottoRank.getReward(),
                    rankCounts.get(lottoRank));
        }
    }
}
