package lotto.model.service;

import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.WinningNumbers;
import lotto.model.dto.LottoResultDTO;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoCheckService {
    private final WinningNumbers winningNumbers;

    public LottoCheckService(WinningNumbers winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    public LottoResultDTO getResult(List<Lotto> lottoList, int totalPrice) {
        List<Rank> ranks = checkAll(lottoList);

        Map<Rank, Long> rankCounts = ranks.stream()
                .collect(Collectors.groupingBy(rank -> rank, Collectors.counting()));

        long totalReward = ranks.stream()
                .mapToLong(Rank::getPrize)
                .sum();

        double profitRate = Math.round(((double) totalReward / totalPrice * 100) * 100) / 100.0;

        return new LottoResultDTO(rankCounts, profitRate);
    }

    private List<Rank> checkAll(List<Lotto> lotto) {
        return lotto.stream()
                .map(this::checkLotto)
                .collect(Collectors.toList());
    }

    private Rank checkLotto(Lotto lotto) {
        int matchCount = (int) lotto.getNumbers().stream()
                .filter(winningNumbers.getWinningNumbers()::contains)
                .count();

        boolean bonusMatched = lotto.getNumbers().contains(winningNumbers.getBonusNumber());

        return Rank.from(matchCount, bonusMatched);
    }
}
