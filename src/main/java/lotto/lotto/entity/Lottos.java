package lotto.lotto.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lotto.lotto.constance.LottoConstance;
import lotto.lotto.response.AnswerResponse;
import lotto.number.generator.NumberGenerator;

public class Lottos {
    private final List<Lotto> values;

    private Lottos(List<Lotto> values) {
        this.values = List.copyOf(values);
    }

    public static Lottos purchase(Money amount, NumberGenerator generator) {
        long lottoQuantity = amount.divide(LottoConstance.LOTTO_PRICE);
        return issue(lottoQuantity, generator);
    }

    private static Lottos issue(long quantity, NumberGenerator generator) {
        List<Lotto> lottos = new ArrayList<>();

        for (long i = 0; i < quantity; i++) {
            lottos.add(new Lotto(generator.run()));
        }

        return new Lottos(lottos);
    }

    public LottoPurchaseResult purchaseResult() {
        return LottoPurchaseResult.of(values);
    }

    public List<LottoResult> winningResults(AnswerResponse answer) {
        return values.stream()
                .map(lotto -> lotto.calculateLottoWinningResult(answer))
                .toList();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Lottos lottos = (Lottos) o;
        return Objects.equals(values, lottos.values);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(values);
    }
}
