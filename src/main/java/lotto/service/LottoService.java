package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.RandomLottoNumber;

import java.util.*;


public class LottoService {
    private final RandomLottoNumber randomLottoNumber;

    public LottoService(RandomLottoNumber randomLottoNumber){
        this.randomLottoNumber = randomLottoNumber;
    }

    public List<Lotto> generateAutoLottoNumbers(int ticketCount){
        List<Lotto> list = new ArrayList<>();

        for(int i = 0 ; i < ticketCount ; i++) {
            Lotto lottoNumbers = new Lotto(randomLottoNumber.getLottoNumbers());
            list.add(lottoNumbers);
        }
        return list;
    }

    public Map<LottoRank, Integer> calculateResult(List<Lotto> lottos, Lotto winningNumbers, int bonusNumber) {
        Map<LottoRank, Integer> result = initResultMap();
        for (Lotto lotto : lottos) {
            LottoRank rank = matchNumbers(lotto, winningNumbers, bonusNumber);
            updateResult(result, rank);
        }
        return result;
    }

    private Map<LottoRank, Integer> initResultMap() {
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            result.put(rank, 0);
        }
        return result;
    }

    private void updateResult(Map<LottoRank, Integer> result, LottoRank rank) {
        if (rank == LottoRank.LOSE) {
            return;
        }
        result.put(rank, result.get(rank) + 1);
    }

    public LottoRank matchNumbers(Lotto lottos, Lotto winningNumbers, int bonusNumber){
        long matchWinningCount = matchWinningCount(lottos, winningNumbers);
        boolean matchBonusNumber = matchBonusCount(lottos, bonusNumber);
        return LottoRank.of((int)matchWinningCount, matchBonusNumber);
    }

    private int matchWinningCount(Lotto lottos, Lotto winningNumbers){
        return (int) lottos.getNumbers().stream()
                .filter(winningNumbers.getNumbers()::contains)
                .count();
    }

    private boolean matchBonusCount(Lotto lottos, int bonusNumber){
        return lottos.getNumbers().contains(bonusNumber);
    }

    public double calculateProfitRatio(Map<LottoRank, Integer> result, int totalPurchaseAmount) {
        long totalPrize = calculateTotalPrize(result);
        double profitRatio = (double) totalPrize / totalPurchaseAmount * 100;
        return Math.round(profitRatio * 10) / 10.0;
    }

    private long calculateTotalPrize(Map<LottoRank, Integer> result) {
        return result.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
    }
}