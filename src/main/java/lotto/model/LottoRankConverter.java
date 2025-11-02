package lotto.model;


import lotto.constant.LottoConstant;
import lotto.dto.LottoMatchInfo;
import lotto.dto.LottoResult;

import java.util.Map;

public class LottoRankConverter {
    private static final Map<Integer, LottoResult> prizeByRank = Map.of(
            1, new LottoResult(LottoConstant.RANK_1_PRIZE, 6, false),
            2, new LottoResult(LottoConstant.RANK_2_PRIZE, 5, true),
            3, new LottoResult(LottoConstant.RANK_3_PRIZE, 5, false),
            4, new LottoResult(LottoConstant.RANK_4_PRIZE, 4, false),
            5, new LottoResult(LottoConstant.RANK_5_PRIZE, 3, false)
    );

    public static LottoResult getLottoResult(int rank){
        return prizeByRank.get(rank);
    }

    public static Integer getRank(LottoMatchInfo lottoMatchInfo){
        if(lottoMatchInfo.matchedCount() < 3){
            return null;
        }
        if(lottoMatchInfo.matchedCount() == 6){
            return 1;
        }
        if(lottoMatchInfo.matchedCount() == 5 && lottoMatchInfo.matchedWithBonusNumber()){
            return 2;
        }
        return 8 - lottoMatchInfo.matchedCount();
    }
}
