package lotto.dto;

import java.util.List;
import lotto.domain.Lotto;

public record Lottos(
    List<Lotto> value
) {

    public static Lottos create(List<Lotto> value) {
        return new Lottos(value);
    }
}
