package lotto.domain;

import java.util.List;

public class Lottos {
    private final List<Lotto> lottoList;

    public Lottos(List<Lotto> lottoList) {
        this.lottoList = List.copyOf(lottoList);
    }

    public List<Lotto> getLottoList() {
        return lottoList;
    }

    public int count() {
        return lottoList.size();
    }

    @Override
    public String toString() {
        return lottoList.toString();
    }
}
