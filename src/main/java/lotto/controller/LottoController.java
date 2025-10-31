package lotto.controller;

import lotto.model.Amount;
import lotto.model.Lotto;
import lotto.model.LottoMachine;
import lotto.model.WinLottoNumber;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private InputView inputView = new InputView();
    private OutputView outputView = new OutputView();

    public void run() {
        Amount amount = setAmount();
        LottoMachine lottoMachine = new LottoMachine(amount);
        outputView.outputIssueLottos(lottoMachine);
        Lotto lotto = setWinLotto();

    }

    //구입금액 예외 및 재시작
    private Amount setAmount() {
        try {
            int inputAmount = inputView.inputAmount();

            return new Amount(inputAmount);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());

            return setAmount();
        }
    }

    //당첨 번호 예외 및 재시작
    private Lotto setWinLotto() {
        try{
            Lotto lotto = new Lotto(inputView.inputWinNumber());

            return lotto;
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());

            return setWinLotto();
        }
    }
}
