package lotto.service;

import static lotto.common.constants.ErrorMessage.ERROR_INVALID_PURCHASE;
import static lotto.common.constants.ErrorMessage.ERROR_PURCHASE_NOT_ZERO;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

import lotto.common.util.ProfitCalculator;
import lotto.common.util.RandomNumbersGenerator;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    private final RandomNumbersGenerator randomNumbersGenerator;

    public LottoService(RandomNumbersGenerator randomNumbersGenerator) {
        this.randomNumbersGenerator = randomNumbersGenerator;
    }

    public List<Lotto> buy(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / 1000;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(new Lotto(randomNumbersGenerator.pick()));
        }

        return lottos;
    }

    private void validatePurchaseAmount(int amount) {
        if (amount == 0) {
            throw illegalArgumentException(ERROR_PURCHASE_NOT_ZERO);
        }

        if (amount < 0 || amount % 1000 != 0) {
            throw illegalArgumentException(ERROR_INVALID_PURCHASE);
        }
    }

    public Result evaluate(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        int totalPrize = 0;

        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.rankOf(lotto);
            counts.merge(rank, 1, Integer::sum);
            totalPrize += rank.prize();
        }

        return new Result(counts, totalPrize);
    }

    public String profitPercent(Result result, int purchaseAmount) {
        return ProfitCalculator.calculate(result.totalPrize(), purchaseAmount);
    }
}
