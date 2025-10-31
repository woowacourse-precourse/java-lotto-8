package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoRepository {

    private List<Lotto> lottoList = new ArrayList<>();
    private List<Integer> prizeNumberList = new ArrayList<>();

    public LottoRepository() {
    }

    public void addLottoList(Lotto lotto) {
        this.lottoList.add(lotto);
    }

    public List<Lotto> getLottoList() {
        return lottoList;
    }

    public void addPrizeNumberList(int prizeNumber) {
        prizeNumberList.add(prizeNumber);
    }

    public List<Integer> getPrizeNumberList() {
        return prizeNumberList;
    }

    public Integer getPrizeNumber(int n) {
        int nCount = 0;
        for(int num : prizeNumberList) {
            if(n == num) nCount++;
        }
        return nCount;
    }
}
