package lotto;

import lotto.domain.LottoMachine;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {


    public static void main(String[] args) {
        InputView inputView = new InputView();
        LottoMachine lottoMachine = new LottoMachine();
        OutputView outputView = new OutputView();
        // TODO: 프로그램 구현

        int amount = inputView.readLottoCount();
        List<Lotto> lottoList = lottoMachine.generateLottos(amount);
        outputView.printMyLottos(lottoList);

        WinningNumbers winningNumbers = inputView.readWinningNumbersAndBonus();



    }
}
