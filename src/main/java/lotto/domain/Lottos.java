package lotto.domain;

import java.util.Collections;
import java.util.List;
import lotto.Lotto;

public class Lottos {

    List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = lottos;
    }

    public List<Lotto> getLottos() {
        return Collections.unmodifiableList(lottos);
    }

    public int getSize() {
        return lottos.size();
    }

    private void validate(List<Lotto> lottos) {
        validateSize(lottos);
    }

    private void validateSize(List<Lotto> lottos) {
        if (lottos.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 로또는 최소 1장 이상이어야 합니다.");
        }
    }

}
