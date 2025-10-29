package lotto.application.port.outbound;

import java.util.List;

public interface LottoNumberGenerator {
    List<Integer> generate();
}
