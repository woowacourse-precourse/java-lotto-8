package lotto.model.service;

import lotto.model.BonusNumber;
import lotto.model.WinningNumber;
import lotto.view.InputView;

public class NumbersReader {

    public static WinningNumber readWinningNumbers(InputView inputView){
        while (true) {
            try {
                String winningNumbers = inputView.pickWinningNumbers();
                return new WinningNumber(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static BonusNumber readBonusNumber(InputView inputView, WinningNumber winningNumber){
        while (true) {
            try {
                String number = inputView.pickBonusNumber();
                BonusNumber bonusNumber = new BonusNumber(number);
                bonusNumber.validateIsDuplicatedWithWinningNumbers(winningNumber.getWinningNumbers());
                return bonusNumber;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

}
