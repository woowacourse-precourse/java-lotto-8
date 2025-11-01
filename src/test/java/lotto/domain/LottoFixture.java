package lotto.domain;

import java.util.Arrays;
import java.util.stream.Collectors;

public class LottoFixture {
    public static Lotto createLotto(int... numbers) {
        return new Lotto(
                Arrays.stream(numbers)
                        .mapToObj(LottoNumber::new)
                        .collect(Collectors.toList())
        );
    }
}