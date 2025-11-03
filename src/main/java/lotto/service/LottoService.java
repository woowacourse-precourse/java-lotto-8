package lotto.service;

import lotto.model.LottoMachine;
import lotto.model.WinnerNumber;

import java.util.List;

public class LottoService {

    LottoMachine lottoMachine;
    WinnerNumber winnerNumber;

    public void generateLottoList(int lottoCount) {
        lottoMachine = new LottoMachine(lottoCount);
    }
    public void generateWinnerNumber(List<Integer> number, Integer bonusNumber) {
        winnerNumber = new WinnerNumber(number, bonusNumber);
    }

    public void printMiddleResult() {
        lottoMachine.printLottos();
    }

    public void makeResult() {
        lottoMachine.setResult(winnerNumber);
    }

    public void printResult() {
        lottoMachine.printResult();
    }
}