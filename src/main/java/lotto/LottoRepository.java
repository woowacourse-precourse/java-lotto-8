package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoRepository {

    private List<Lotto> lottoList = new ArrayList<>();

    public LottoRepository() {
    }

    public void addLottoList(Lotto lotto) {
        this.lottoList.add(lotto);
    }

    public List<Lotto> getLottoList() {
        return lottoList;
    }
}
