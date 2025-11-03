package lotto.domain;

import lotto.constants.LottoRank;
import lotto.dto.LottoResult;
import lotto.dto.WinningLotto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static lotto.constants.LottoConstants.LOTTO_UNIT_PRICE;

public class LottoResultChecker {
    private static final int ROUNDING_SCALE = 1;                            // 소수점 한 자리까지 표현
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP; // 반올림

    public LottoResult check(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<LottoRank, Integer> lottoRankMatchResult = matchLottoRank(lottos, winningLotto);
        BigDecimal returnRate = checkReturnRate(lottos.size(), lottoRankMatchResult);

        return new LottoResult(lottoRankMatchResult, returnRate);
    }

    private Map<LottoRank, Integer> matchLottoRank(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<LottoRank, Integer> lottoRankMatchResult = new TreeMap<>(Comparator.reverseOrder());
        for (LottoRank lottoRank : LottoRank.values()) {
            lottoRankMatchResult.put(lottoRank, 0);
        }

        for (Lotto lotto : lottos) {
            int matchCount = lotto.matchCount(winningLotto.winningLotto());
            boolean bonus = lotto.contains(winningLotto.bonusNumber());
            LottoRank lottoRank = LottoRank.findRank(matchCount, bonus);
            if (lottoRank != null) {
                lottoRankMatchResult.merge(lottoRank, 1, Integer::sum);
            }
        }

        return lottoRankMatchResult;
    }

    private BigDecimal checkReturnRate(int lottoSize, Map<LottoRank, Integer> lottoRankMatchResult) {
        int amount = lottoSize * LOTTO_UNIT_PRICE;
        int prizeAmount = lottoRankMatchResult.keySet().stream()
                .mapToInt(lottoRank -> lottoRank.prizeAmount() * lottoRankMatchResult.get(lottoRank))
                .sum();

        return BigDecimal.valueOf(prizeAmount)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(amount), ROUNDING_SCALE, ROUNDING_MODE);
    }
}
