package lotto.domain;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.dto.LottoDto;

public class LottoWinningChecker {

    public Map<LottoRank, Integer> lottoWinningCalculator(List<LottoDto> issuedLottos, LottoDto winningLotto,
                                                          LottoNumber bonusNumber) {
        Map<LottoRank, Integer> results = setResults();

        for (LottoDto issuedLotto : issuedLottos) {
            LottoRank rank = determineRank(issuedLotto, winningLotto, bonusNumber);
            if (rank != LottoRank.MISS) {
                results.put(rank, results.get(rank) + 1);
            }
        }
        return results;
    }

    public long calculateTotalPrize(Map<LottoRank, Integer> results){
        long totalPrize = 0L;
        for (Map.Entry<LottoRank, Integer> entry : results.entrySet()){
            LottoRank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (long) rank.getPrizeMoney() * count;
        }
        return totalPrize;
    }

    private Map<LottoRank, Integer> setResults() {
        Map<LottoRank, Integer> results = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            results.put(rank, 0);
        }
        return results;
    }

    private LottoRank determineRank(LottoDto issuedLotto, LottoDto winningLotto, LottoNumber bonusNumber) {
        int matchCount = checkMatchCount(issuedLotto, winningLotto);
        boolean hasBonus = checkBonusMatch(issuedLotto, bonusNumber);
        return LottoRank.checkRank(matchCount, hasBonus);
    }

    private int checkMatchCount(LottoDto issuedLotto, LottoDto winningLotto) {
        Set<Integer> winningLottoSet = new HashSet<>(winningLotto.getNumbers());
        Set<Integer> issuedLottoSet = new HashSet<>(issuedLotto.getNumbers());
        winningLottoSet.retainAll(issuedLottoSet);
        return winningLottoSet.size();
    }

    private boolean checkBonusMatch(LottoDto issuedLotto, LottoNumber bonusNumber) {
        return issuedLotto.getNumbers().contains(bonusNumber.getNumber());
    }

}
