package service;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class LottoService {

    private List<List<Integer>> randomNumbers;


    public List<Integer> makeWinningNumbers() {
        List<Integer> winningNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return winningNumbers;
    }


    public void makeAllNumbers(int count) {
        for (int i = 0; i < count; i++) {
            randomNumbers.add(makeWinningNumbers());
        }
    }










}
