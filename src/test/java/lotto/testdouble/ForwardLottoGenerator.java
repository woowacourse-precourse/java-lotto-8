package lotto.testdouble;

import java.util.Arrays;
import java.util.List;
import lotto.domain.LottoNumber;
import lotto.domain.LottoNumberGenerator;

public class ForwardLottoGenerator implements LottoNumberGenerator {

    private final List<LottoNumber> numbers;

    public ForwardLottoGenerator(Integer... numbers) {
        this.numbers = Arrays.stream(numbers).map(LottoNumber::new).toList();
    }

    @Override
    public List<LottoNumber> generate() {
        return List.copyOf(numbers);
    }
}
