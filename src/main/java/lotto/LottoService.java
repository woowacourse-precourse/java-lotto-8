package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class LottoService {


    public List<Integer> makeWinningNumbers() {
        List<Integer> winningNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return winningNumbers;
    }


}
