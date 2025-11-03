package lotto.domain.lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lottos {
    private final List<Lotto> lottoList;

    private Lottos(List<Lotto> lottoList) {
        this.lottoList = new ArrayList<>(lottoList);
    }

    public static Lottos from(List<Lotto> lottoList) {
        return new Lottos(lottoList);
    }

    public List<Lotto> getLottoList() {
        return Collections.unmodifiableList(this.lottoList);
    }

    public List<LottoGrade> getLottoGrades(WinningLotto winningLotto) {
        return lottoList
            .stream()
            .map(e -> winningLotto.calculateRank(e.getNumbers()))
            .toList();
    }
}
