package lotto.controller;

import lotto.Lotto;
import lotto.model.Customer;
import lotto.model.LottoMachine;
import lotto.parser.BonusNumberParser;
import lotto.parser.MoneyParser;
import lotto.parser.NumbersParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    public void start() {
        Customer customer = new Customer(setMoney());
        customer.buyLotto();
        OutputView.printDrawedLottoList(customer);

        Lotto winningLotto = setWinningLotto();
        int bonusNumber = setBonusNumber(winningLotto);
        compareLotto(customer, winningLotto, bonusNumber);
        OutputView.printLottoResult();
        OutputView.printProfit(LottoMachine.calculateProfit(customer.payedMoney));
    }

    public int setMoney() {
        int money;

        while (true) {
            String moneyInput = InputView.getMoney();
            try {
                money = MoneyParser.parse(moneyInput);
                return money;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Lotto setWinningLotto() {
        List<Integer> winningNumbers = new ArrayList<>();

        while (true) {
            String winningNumbersInput = InputView.getLottoNumbers();
            try {
                winningNumbers = NumbersParser.parse(winningNumbersInput);
                Lotto winningLotto = new Lotto(winningNumbers);
                return winningLotto;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int setBonusNumber(Lotto winningLotto) {
        while (true) {
            String bonusNumberInput = InputView.getBonusNumber();
            try {
                int bonusNumber = BonusNumberParser.parse(bonusNumberInput);
                winningLotto.checkBonusNumber(bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void compareLotto(Customer customer, Lotto winningLotto, int bonusNumber) {
        for(Lotto lotto : customer.drawedLotto) {
            LottoMachine.updateStatistics(winningLotto.compare(lotto, bonusNumber));
        }
    }
}

