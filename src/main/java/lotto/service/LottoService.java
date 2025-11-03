package lotto.service;

import lotto.domain.*;

import java.util.ArrayList;
import java.util.List;

public class LottoService {
    private Amount amount;
    private PlayerLotto playerLotto;
    private List<List<Integer>> result;

    public PlayerLotto getPlayerLotto(Amount amount) {
        this.amount = amount;
        this.playerLotto = new PlayerLotto(amount.getCount());
        return playerLotto;
    }

    public List<List<Integer>> getResult(WinningLotto winningLotto, Bonus bonus) {
        setBoard();
        addScore(winningLotto, bonus);
        return result;
    }

    private void setBoard() {
        result = new ArrayList<>();
        result.add(new ArrayList<>());
        result.add(new ArrayList<>());
        result.add(new ArrayList<>());
        result.add(new ArrayList<>());
        result.add(new ArrayList<>());
    }

    private void addScore(WinningLotto winningLotto, Bonus bonus) {
        for (int i = 0; i < amount.getCount(); i++) {
            Lotto checkTarget = playerLotto.getLotto(i);
            int count = winningLotto.getSameCount(checkTarget);
            int resultNum;
            if (count > 2 && count < 5) {
                resultNum = count - 3;
            } else if (count == 5) {
                // 보너스 해당 -2 / 아닐 시 - 3
                resultNum = count - checkBonus(checkTarget, bonus);
            } else if (count == 6) {
                resultNum = count - 2;
            } else {
                continue;
            }
            result.get(resultNum).add(i);
        }
    }

    private int checkBonus(Lotto checkTarget, Bonus bonus) {
        int bonusNum = bonus.getNumber();
        if (checkTarget.isContain(bonusNum)) {
            return 2;
        } else {
            return 3;
        }
    }
}
