package lotto;

import java.util.List;
import java.util.stream.Collectors;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        validateLottos(lottos);
        this.lottos = List.copyOf(lottos); // 불변
    }

    private void validateLottos(List<Lotto> lottos) {
        if (lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 1장 이상의 로또가 필요합니다.");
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
