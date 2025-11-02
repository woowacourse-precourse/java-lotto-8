package lotto.service;

import lotto.BonusNumber;
import lotto.Lotto;
import lotto.Rank;
import lotto.WinningNumbers;
import lotto.WinningTicket;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoMatchServiceImpl implements LottoMatchService {
    private static final int BONUS_CHECK_MATCH_COUNT = 5;

    @Override
    public Map<Rank, Integer> matchAll(List<Lotto> lottos, WinningTicket winningTicket) {
        return lottos.stream()
                .map(lotto -> match(lotto, winningTicket))
                .filter(rank -> rank != Rank.NONE)
                .collect(Collectors.groupingBy(
                        rank -> rank,
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                ));
    }

    @Override
    public Rank match(Lotto lotto, WinningTicket winningTicket) {
        int matchCount = calculateMatchCount(lotto, winningTicket.getWinningNumbers());
        boolean matchBonus = checkBonusMatch(lotto, winningTicket.getBonusNumber(), matchCount);
        return Rank.getRank(matchCount, matchBonus);
    }

    private int calculateMatchCount(Lotto lotto, WinningNumbers winningNumbers) {
        List<Integer> lottoNumbers = lotto.getNumbers();
        List<Integer> winningNumberList = winningNumbers.getNumbers();
        return (int) lottoNumbers.stream()
                .filter(winningNumberList::contains)
                .count();
    }

    private boolean checkBonusMatch(Lotto lotto, BonusNumber bonusNumber, int matchCount) {
        if (matchCount != BONUS_CHECK_MATCH_COUNT) {
            return false;
        }
        return lotto.getNumbers().contains(bonusNumber.getNumber());
    }
}