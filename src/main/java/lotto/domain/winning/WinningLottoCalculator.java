package lotto.domain.winning;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.lotto.Lotto;
import lotto.domain.rank.LottoRank;
import lotto.domain.ticket.LottoTicket;
import lotto.dto.LottoInfo;
import lotto.dto.LottoResultInfo;

public class WinningLottoCalculator {
    private final static int DECIMAL_SCALE = 1;

    public WinningLottoCalculator() {
    }

    public EnumMap<LottoRank, Integer> matchLottoRank(List<LottoInfo> userLottos, WinningLotto winningLotto) {
        EnumMap<LottoRank, Integer> result = initRankMap();
        userLottos.stream()
                .forEach(lotto -> updateRankCount(result, lotto, winningLotto));
        return result;
    }

    public List<LottoResultInfo> organizeLottoResult(EnumMap<LottoRank, Integer> lottoRankResult) {
        return lottoRankResult.entrySet().stream()
                .filter(entry -> entry.getKey() != LottoRank.NONE)
                .map(entry -> makeLottoResultInfo(entry.getKey(), entry.getValue()))
                .toList();
    }

    public BigDecimal calculateReturns(List<LottoResultInfo> lottoResult, LottoTicket lottoTicket) {
        BigDecimal totalCash = BigDecimal.valueOf(lottoTicket.cash);
        long totalPrize = 0L;

        for (LottoResultInfo result : lottoResult) {
            totalPrize += result.totalPrize();
        }

        BigDecimal totalPrizeDecimal = BigDecimal.valueOf(totalPrize);

        return totalPrizeDecimal
                .divide(totalCash, DECIMAL_SCALE + 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(DECIMAL_SCALE, RoundingMode.HALF_UP);
    }

    private EnumMap<LottoRank, Integer> initRankMap() {
        EnumMap<LottoRank, Integer> rankMap = new EnumMap<>(LottoRank.class);

        for (LottoRank rank : LottoRank.values()) {
            rankMap.put(rank, 0);
        }
        return rankMap;
    }

    private void updateRankCount(EnumMap<LottoRank, Integer> rankMap, LottoInfo userLotto, WinningLotto winningLotto) {
        LottoRank rank = determineLottoRank(userLotto, winningLotto);
        rankMap.put(rank, rankMap.get(rank) + 1);
    }

    private LottoRank determineLottoRank(LottoInfo lottoInfo, WinningLotto winningLotto) {
        Lotto winning = winningLotto.winningLotto;
        List<Integer> userLottoNumbers = lottoInfo.lottoNumbers();
        int matchCount = countMatch(userLottoNumbers, winning.getNumbers());
        boolean matchBonus = winningLotto.isMatchBonusBall(userLottoNumbers);
        return LottoRank.matchRank(matchCount, matchBonus);
    }

    private int countMatch(List<Integer> userNumbers, List<Integer> winningNumbers) {
        Set<Integer> intersection = new HashSet<>(userNumbers);
        intersection.retainAll(winningNumbers);
        return intersection.size();
    }

    private LottoResultInfo makeLottoResultInfo(LottoRank rank, Integer rankCount) {
        long totalPrize = calculateTotalPrize(rank, rankCount);

        return new LottoResultInfo(
                rank.matchCount(),
                rankCount,
                rank.requireBonus(),
                rank.getPrize(),
                totalPrize
        );
    }

    private long calculateTotalPrize(LottoRank rank, int count) {
        return (long) rank.getPrize() * count;
    }
}
