package lotto.controller;

import lotto.model.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.HashSet;
import java.util.Set;

public class LottoController {
    private InputView inputView = new InputView();
    private OutputView outputView = new OutputView();

    public void run() {
        Amount amount = setAmount();
        LottoMachine lottoMachine = new LottoMachine(amount);
        outputView.outputIssueLottos(lottoMachine.getLottos());
        Lotto winLotto = setWinLotto();
        WinLottoNumber winLottoNumber = new WinLottoNumber(winLotto, setBonusNumber(winLotto));
        WinLottos winLottos = new WinLottos(winLottoNumber, lottoMachine.getLottos());
        WinResult winResult = new WinResult(winLottos.getWinResult(), amount.getAmount());
        outputView.outputResult(winResult);
    }

    //구입금액 예외 및 재시작
    private Amount setAmount() {
        while (true) {
            try {
                int inputAmount = inputView.inputAmount();
                return new Amount(inputAmount);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    //당첨 번호 예외 및 재시작
    private Lotto setWinLotto() {
        try {
            Lotto lotto = new Lotto(inputView.inputWinNumber());

            return lotto;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

            return setWinLotto();
        }
    }

    //보너스 번호 예외 및 재시작
    private int setBonusNumber(Lotto winLotto) {
        Set<Integer> set = new HashSet<>();
        boolean checkOverlap = false;

        for (Integer num : winLotto.getNumbers()) {
            set.add(num);
        }

        try {
            int BonusNumber = inputView.inputBonusNumber();
            validateBonusNumberOverlap(winLotto, BonusNumber);
            validateBonusNumberSize(BonusNumber);

            return BonusNumber;
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());

            return setBonusNumber(winLotto);
        }
    }

    private void validateBonusNumberOverlap(Lotto winLotto, int BonusNumber) {
        Set<Integer> set = new HashSet<>();
        boolean checkOverlap = false;

        for (Integer num : winLotto.getNumbers()) {
            set.add(num);
        }

        if (set.contains(BonusNumber)) {
            throw new IllegalArgumentException("보너스 번호가 당첨 번호와 중복 됩니다.");
        }
    }

    private void validateBonusNumberSize(int BonusNumber) {
        if (BonusNumber <= 0 || BonusNumber > 45) {
            throw new IllegalArgumentException("보너스 번호는 1 ~ 45 사이의 숫자만 입력 가능합니다.");
        }
    }
}
