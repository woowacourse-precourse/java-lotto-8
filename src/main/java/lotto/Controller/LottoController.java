package lotto.Controller;

import java.util.List;

import lotto.Service.LottoCalculate;
import lotto.Service.LottoComparer;
import lotto.Service.LottoGenerator;
import lotto.Service.Validator;
import lotto.View.LottoInput;
import lotto.Service.NewLotto;
import lotto.View.LottoOutput;

public class LottoController {
    private LottoInput input = new LottoInput();
    private LottoOutput output = new LottoOutput();
    private LottoComparer lottoComparer = new LottoComparer();
    private LottoCalculate lottoCalculator = new LottoCalculate();
    private NewLotto lottos = new NewLotto();
    private List<Integer> winningLotto;
    private int bonusNumber;

    public void lottoStart() {
        loadInputs();

        lottoComparer.compareLotto(lottos.getLottoList(), winningLotto, bonusNumber);
        List<Integer> results = lottoComparer.getWinningCnt();
        long totalIncome = lottoCalculator.calculateTotalIncome(results);
        double incomeRate = lottoCalculator.calculateIncomeRate(
                lottos.getLottoList(), totalIncome);
        printResultsController(results, incomeRate);
    }

    private void loadInputs() {
        int lottoAmount;

        lottoAmount = loadPriceAmount();
        loadLottoNums(lottoAmount);
        loadWinningNums();
        loadBonusNumber();
    }

    private void printResultsController(List<Integer> results, double rate) {
        output.printAmount(lottos.getLottoList().size());
        output.printLottos(lottos.getLottoList());
        output.printWinners(results);
        output.printIncomeRate(rate);
    }

    private int loadPriceAmount() {
        while(true) {
            try {
                String priceInput = input.readPurchasePrice();
                int price = Validator.validatePrice(priceInput);

                return Validator.validateAmount(price);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void loadLottoNums(int amount) {
        for (int i = 0; i < amount; i++) {
            List<Integer> nums = LottoGenerator.randomNumsGenerator();
            lottos.createLotto(nums);
        }
    }

    private void loadWinningNums() {
        while(true) {
            try{
                String winInput = input.readWinningNums();
                this.winningLotto = Validator.validateLottoNums(winInput);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

    }

    private void loadBonusNumber() {
        while(true) {
            try{
                String bonusInput = input.readBonusNum();
                this.bonusNumber = Validator.parseString(bonusInput);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
