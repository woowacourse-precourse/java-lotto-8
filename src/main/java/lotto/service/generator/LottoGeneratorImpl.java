package lotto.service.generator;

import java.util.List;
import java.util.stream.LongStream;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.Lottos;
import lotto.domain.money.Money;
import static lotto.constant.ErrorMessage.INVALID_LOTTO_ORDER;

public class LottoGeneratorImpl implements LottoGenerator {
    private final LottoNumberPicker lottoNumberPicker;

    public LottoGeneratorImpl(LottoNumberPicker lottoNumberPicker) {
        this.lottoNumberPicker = lottoNumberPicker;
    }

    @Override
    public Lottos createLottos(Money money) {
        long numberOfLottoCount = money.getNumberOfLottoCount();
        List<Lotto> lottoList = LongStream.range(0, numberOfLottoCount).mapToObj(
            e -> {
                List<Integer> uniqueNumberList = lottoNumberPicker.getLottoNumberList();
                validateAscending(uniqueNumberList);
                return new Lotto(uniqueNumberList);
            }
        ).toList();
        return Lottos.from(lottoList);
    }

    private void validateAscending(List<Integer> numbers) {
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i - 1) > numbers.get(i)) {
                throw new IllegalArgumentException(INVALID_LOTTO_ORDER);
            }
        }
    }
}
