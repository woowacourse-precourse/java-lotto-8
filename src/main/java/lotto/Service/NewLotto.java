package lotto.Service;

import lotto.Lotto;
import java.util.ArrayList;
import java.util.List;

public class NewLotto {
    private List<Lotto> lottoList = new ArrayList<>();

    public void createLotto(List<Integer> lottoNums) {
        Lotto newLotto = new Lotto(lottoNums);

        lottoList.add(newLotto);
    }

    public List<Lotto> getLottoList() {
        return this.lottoList;
    }
}
