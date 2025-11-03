package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;
import lotto.exception.ErrorCode;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = lottos;
    }

    private void validate(List<Lotto> lottos) {
        if(lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException(ErrorCode.NO_ELEMENT_LOTTOS.getMessage());
        }
    }

    public void judgeAll(WinningLotto winningLotto) {
        lottos.stream()
                .map(winningLotto::judge)
                .forEach(LottoPrize::countUp);
    }

    public int count() {
        return lottos.size();
    }

    @Override
    public String toString() {
        return lottos.stream()
                .map(Lotto::toString)
                .collect(Collectors.joining("\n"));
    }
}
