package lotto.domain;

import lotto.domain.generator.RandomLottoNumberGenerator;
import lotto.exception.ErrorMessage;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LottoMachine {
    private final RandomLottoNumberGenerator lottoNumberGenerator;

    public LottoMachine() {
        this.lottoNumberGenerator = new RandomLottoNumberGenerator();
    }

    public List<Lotto> purchase(int quantity) {
        validateQuantity(quantity);
        return Stream.generate(lottoNumberGenerator::generate)
                .limit(quantity)
                .map(Lotto::new)
                .collect(Collectors.toList());
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_QUANTITY.message());
        }
    }
}

