package service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.List;

public class LottoService {

    private List<List<Integer>> randomNumbers;
    private final Lotto lotto;

    public LottoService(Lotto lotto) {
        this.lotto = lotto;
    }

    public List<Integer> makeWinningNumbers() {
        List<Integer> winningNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return winningNumbers;
    }


    public void makeAllNumbers(int count) {
        for (int i = 0; i < count; i++) {
            randomNumbers.add(makeWinningNumbers());
        }
    }


    public void countMatchingNumber(int bonusNumber) {

        for (List<Integer> randomNumber : randomNumbers) {
            long value = lotto.countMatchNumbers(randomNumber);

            if (value == 5 && isBonus(bonusNumber, randomNumber)) {

            }
        }
    }

    private boolean isBonus(int bonusNumber, List<Integer> randomNumber) {
        return randomNumber.contains(bonusNumber);
    }


}
