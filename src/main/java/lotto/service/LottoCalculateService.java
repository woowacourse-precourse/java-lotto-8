package lotto.service;

import lotto.LottoConstants;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.LottoResult;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LottoCalculateService {
    public LottoResult summingLottoResult(List<Lotto> lottos, WinningLotto winningLotto, BonusNumber bonusNumber) {
        Map<Rank, Integer> earnedRanks = lottos.stream()
                .map(lotto -> calculateRank(lotto, winningLotto, bonusNumber))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        () -> new EnumMap<>(Rank.class), //enum map으로 최적화
                        Collectors.summingInt(rank -> 1)
                ));
        return new LottoResult(earnedRanks, calculateProfitRate(lottos.size(), earnedRanks));
    }

    private Optional<Rank> calculateRank(Lotto lotto, WinningLotto winningLotto, BonusNumber bonusNumber) {
        int matchCount = lotto.countWinningLottoMatches(winningLotto);
        boolean hasBonusMatch = lotto.hasBonusNumberMatch(bonusNumber);
        return Rank.findRank(matchCount, hasBonusMatch);
    }

    private double calculateProfitRate(int purchasedLottoAmount, Map<Rank, Integer> earnedRanks) {
        if(purchasedLottoAmount == 0) return 0.0; //zero divide 방어 코드
        long usedMoney = (long) purchasedLottoAmount * LottoConstants.LOTTO_PRICE;
        long profit = earnedRanks.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
        return ((double) profit / usedMoney) * 100.0;
    }
}
