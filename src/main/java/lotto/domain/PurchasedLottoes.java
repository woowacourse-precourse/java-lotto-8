package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.util.ErrorMessage;
import java.util.stream.Collectors;

public class PurchasedLottoes {
    private final List<Lotto> lottoes;

    private PurchasedLottoes(List<Lotto> lottoes) {
        validate(lottoes);
        this.lottoes = Collections.unmodifiableList(new ArrayList<>(lottoes));
    }

    public static PurchasedLottoes from(List<Lotto> lottoes) {
        return new PurchasedLottoes(lottoes);
    }

    private static void validate(List<Lotto> lottoes) {
        if (lottoes == null || lottoes.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_IS_EMPTY.getMessage());
        }
    }

    public List<Lotto> getLottoes() {
        return this.lottoes;
    }

    public LottoResults checkResults(WinningLotto winningLotto) {
        Map<LottoRank, Integer> stats = new EnumMap<>(LottoRank.class);
        for (Lotto lotto : this.lottoes) {
            LottoRank rank = winningLotto.calculateRank(lotto);
            stats.put(rank, stats.getOrDefault(rank, 0) + 1);
        }
        return new LottoResults(stats);
    }

    @Override
    public String toString() {
        return lottoes.stream()
            .map(Lotto::toString)
            .collect(Collectors.joining("\n"));
    }
}
