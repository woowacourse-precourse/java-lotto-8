package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class Lottos {
    public static int PRICE_PER_LOTTO = 1000;
    public static LottoNumberGenerator lottoNumberGenerator = new LottoNumberGenerator();

    private final List<Lotto> lottos;

    private Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public static Lottos of(List<Lotto> lottos) {
        return new Lottos(lottos);
    }

    public static Lottos buy(Money money) {
        List<Lotto> lottoList = new ArrayList<>();
        long count = money.divide(Money.from(PRICE_PER_LOTTO));
        for (int i = 0; i < count; i++) {
            lottoList.add(Lotto.of(lottoNumberGenerator.generate()));
        }
        return new Lottos(lottoList);
    }

    public List<LottoRank> evaluateRank(Lotto winningNumbers, LottoNumber bonusNumber) {
        return lottos.stream()
                .map(lotto -> LottoRank.matchRank(lotto.matchNumbers(winningNumbers), lotto.hasBonusNumber(bonusNumber)))
                .toList();
    }

    public int count() {
        return lottos.size();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for(Lotto lotto : lottos) {
            stringBuilder.append(lotto);
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }
}
