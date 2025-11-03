package lotto.service;

import java.text.NumberFormat;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.Money;
import lotto.domain.WinningNumber;
import lotto.domain.constant.Numbers;

public class LottoService {
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    public List<Lotto> buyLotto(Money money) {
        return IntStream.range(0, money.amount() / money.lottoPrice())
            .mapToObj(lotto -> new Lotto(lottoGenerator.generateLotto()))
            .toList();
    }

    public Map<LottoRank, Integer> winnerConfirm(List<Lotto> lottos, WinningNumber number) {
        Map<LottoRank, Integer> lottoResult = new EnumMap<>(LottoRank.class);

        for (Lotto lotto : lottos) {
            LottoRank lottoRank = LottoRank.of(number.countSameNumbers(lotto), number.isBonusNumberContains(lotto));
            if (lottoRank == LottoRank.NOTHING) {
                continue;
            }

            lottoResult.put(lottoRank, lottoResult.getOrDefault(lottoRank, 0) + 1);
        }

        return lottoResult;
    }

    public String calculateYield(Map<LottoRank, Integer> lottoResult, Money money) {
        long income = 0;
        for (Map.Entry<LottoRank, Integer> entry : lottoResult.entrySet()) {
            income += entry.getKey().prize() * (long) entry.getValue();
        }

        int allCost = money.amount();
        long yield = (income * Numbers.PERCENT_SCALE_DECIMAL + allCost / 2) / allCost;

        long integer = yield / 10;
        long firstDecimal = yield % 10;

        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.KOREA);
        return numberFormat.format(integer) + "." + firstDecimal + "%";
    }
}
