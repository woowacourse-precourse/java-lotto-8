package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_LOTTO_AMOUNT;
import static lotto.global.ValidateMessage.INVALID_LOTTO_AMOUNT_MINIMUM;
import static lotto.global.ValidateMessage.INVALID_LOTTO_COUNT;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Objects;

public final class Lottos {

    public static final int LOTTO_PRICE = 1000;

    private final List<Lotto> lottos;

    private Lottos(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = List.copyOf(lottos);
    }

    public static Lottos of(List<Lotto> lottos) {
        return new Lottos(lottos);
    }

    public static Lottos buy(int amount, NumberGenerator randomNumber) {
        validateAmount(amount);
        int lottoCount = amount / LOTTO_PRICE;

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottos.add(new Lotto(randomNumber.generate()));
        }

        return new Lottos(lottos);
    }

    public LottoResult calculateResult(WinningLotto winningLotto) {
        EnumMap<Rank, Integer> winningCounts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            winningCounts.put(rank, 0);
        }

        long totalWinningAmount = getTotalAmount(winningLotto, winningCounts);

        double totalInvestment = getInvestment();
        double returnRate = (totalWinningAmount / totalInvestment) * 100.0;

        return new LottoResult(winningCounts, returnRate);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    private void validate(List<Lotto> lottos) {
        if (lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException(INVALID_LOTTO_COUNT.toString());
        }
    }

    private static void validateAmount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(INVALID_LOTTO_AMOUNT_MINIMUM.toString());
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException(INVALID_LOTTO_AMOUNT.toString());
        }
    }

    private long getTotalAmount(WinningLotto winningLotto, EnumMap<Rank, Integer> winningCounts) {
        long totalWinningAmount = 0;
        for (Lotto userLotto : lottos) {
            int matchCount = winningLotto.getMatchCount(userLotto);
            boolean bonusMatch = winningLotto.isBonusNumberMatch(userLotto);
            Rank rank = Rank.findByMatch(matchCount, bonusMatch);
            winningCounts.put(rank, winningCounts.get(rank) + 1);
            totalWinningAmount += rank.getWinningAmount();
        }
        return totalWinningAmount;
    }

    private double getInvestment() {
        return (double) lottos.size() * LOTTO_PRICE;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Lottos) obj;
        return Objects.equals(this.lottos, that.lottos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lottos);
    }

}
