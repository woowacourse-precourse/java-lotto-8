package lotto;

import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;
    private final int quantity;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
        this.quantity = lottos.size();
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        List<String> result = lottos.stream()
                .map(Lotto::toString)
                .toList();
        return String.join("\n", result);
    }

    public List<MatchedResult> getMatchedResults(int[] winningNumbers, int bonusNumber) {
        return lottos.stream()
                .map(lotto -> {
                    int count = lotto.countMatches(winningNumbers);
                    boolean isMatch = lotto.isMatchedBonus(bonusNumber);
                    return new MatchedResult(count, isMatch);
                })
                .toList();
    }
}
