package lotto.domain;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.dto.LottoDto;

public class IssuedLotto {

    private final List<Lotto> lottos;

    public IssuedLotto(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public Map<LottoRank, Integer> calculateResults(LottoDto winningLotto, LottoNumber bonusNumber) {
        Map<LottoRank, Integer> results = setResults();
        for (Lotto lotto : this.lottos) {
            LottoRank rank = determineRank(lotto, winningLotto, bonusNumber);
            if (rank != LottoRank.MISS) {
                results.put(rank, results.get(rank) + 1);
            }
        }
        return results;
    }

    public List<LottoDto> toDto() {
        return lottos.stream()
                .map(Lotto::toDto)
                .collect(Collectors.toList());
    }

    private Map<LottoRank, Integer> setResults() {
        Map<LottoRank, Integer> results = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            results.put(rank, 0);
        }
        return results;
    }

    private LottoRank determineRank(Lotto issuedLotto, LottoDto winningLotto, LottoNumber bonusNumber) {
        int matchCount = checkMatchCount(issuedLotto, winningLotto);
        boolean hasBonus = checkBonusMatch(issuedLotto, bonusNumber);
        return LottoRank.checkRank(matchCount, hasBonus);
    }

    private int checkMatchCount(Lotto issuedLotto, LottoDto winningLotto) {
        Set<Integer> winningLottoSet = new HashSet<>(winningLotto.numbers());
        Set<Integer> issuedLottoSet = new HashSet<>(issuedLotto.getNumbers());
        winningLottoSet.retainAll(issuedLottoSet);
        return winningLottoSet.size();
    }

    private boolean checkBonusMatch(Lotto issuedLotto, LottoNumber bonusNumber) {
        return issuedLotto.getNumbers().contains(bonusNumber.getNumber());
    }

}
