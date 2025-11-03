package lotto.Service;

import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoComparer {
    private List<Integer> winningCnt = new ArrayList<>();

    public LottoComparer() {
        for (int i = 0; i < 5; i++) {
            this.winningCnt.add(0);
        }
    }

    public void compareLotto(List<Lotto> lottoList, List<Integer> winning, int bonus) {
        for(Lotto lotto : lottoList) {
            int equalCnt = checkWinning(lotto, winning, bonus);
            setIncome(equalCnt);
        }
    }

    private int checkWinning(Lotto lotto, List<Integer> winning, int bonus) {
        List<Integer> lottoNums = lotto.getNumbers();
        int equalCnt = 0;

        for(Integer i : lottoNums) {
            boolean isExist = winning.contains(i);
            if(isExist) equalCnt++;
        }

        if(equalCnt == 5) {
            if(checkBonus(lotto, bonus)) equalCnt = 7;
        }

        return equalCnt;
    }

    private boolean checkBonus(Lotto lotto, int bonus) {
        boolean isBonus = false;
        List<Integer> lottoNums = lotto.getNumbers();

        for(Integer i : lottoNums) {
            if (i == bonus) {
                isBonus = true;
                break;
            }
        }

        return isBonus;
    }

    private void setIncome(int equalCnt) {
        if(equalCnt == 3) winningCnt.set(4, winningCnt.get(4) + 1);
        if(equalCnt == 4) winningCnt.set(3, winningCnt.get(3) + 1);
        if(equalCnt == 5) winningCnt.set(2, winningCnt.get(2) + 1);
        if(equalCnt == 7) winningCnt.set(1, winningCnt.get(1) + 1);
        if(equalCnt == 6) winningCnt.set(0, winningCnt.get(0) + 1);
    }

    public List<Integer> getWinningCnt() {
        return this.winningCnt;
    }
}
