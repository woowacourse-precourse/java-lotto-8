package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;
import lotto.common.ErrorMessage;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        validateLottos(lottos);
        this.lottos = List.copyOf(lottos); // 불변
    }

    private void validateLottos(List<Lotto> lottos) {
        if (lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_LOTTOS.getMessage());
        }
    }

    public List<Rank> compareLottos(WinningNumbers winningNumbers) {
        return lottos.stream()
                .map(winningNumbers::compare)
                .collect(Collectors.toList());
    }

    public int size() {
        return lottos.size();
    }

    public List<Lotto> getLottos() {
        return lottos;
    }
}
