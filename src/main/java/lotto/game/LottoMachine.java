package lotto.game;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.LongStream;
import lotto.error.GameException;
import lotto.lotto.Lotto;
import lotto.lotto.LottoBundle;
import lotto.error.ErrorCode;

public class LottoMachine {

    public LottoBundle buy(Money purchaseAmount) {
        validateMoney(purchaseAmount);
        Long lottoCount = purchaseAmount.divideBy(Lotto.PRICE);

        List<Lotto> generatedLottoList = LongStream.range(0, lottoCount)
                .mapToObj(i -> generateLotto())
                .toList();

        return new LottoBundle(generatedLottoList);
    }

    private Lotto generateLotto() {
        List<Integer> uniqueNumbers = Randoms.pickUniqueNumbersInRange(
                Lotto.MIN_VALUE, Lotto.MAX_VALUE, Lotto.NUMBER_COUNT);

        return new Lotto(uniqueNumbers);
    }

    private void validateMoney(Money purchaseAmount) {
        if (purchaseAmount.isLessThan(Lotto.PRICE)) {
            throw new GameException(ErrorCode.VALIDATION_PURCHASE_AMOUNT);
        }
    }

}
