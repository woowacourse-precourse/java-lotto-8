package lotto.Controller;

import java.util.List;

import lotto.Service.LottoComparer;
import lotto.Service.Validator;
import lotto.View.LottoInput;
import lotto.Service.NewLotto;

public class LottoController {
    private LottoInput input = new LottoInput();
    private LottoComparer lottoComparer = new LottoComparer();
    private NewLotto lottos = new NewLotto();
    private List<Integer> winningLotto;
    private int bonusNumber;

    public void lottoStart() {
        readInputs();

        lottoComparer.compareLotto(lottos.getLottoList(), winningLotto, bonusNumber);
        List<Integer> results = lottoComparer.getWinningCnt();
    }

    private void readInputs() {
        int lottoAmount;

        lottoAmount = readPriceAmount();
        readLottoNums(lottoAmount);
        readWinningNums();
        readBonusNumber();
    }

    private void printResults(List<Integer> results) {

    }

    private int readPriceAmount() {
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

    private void readLottoNums(int amount) {
        int cnt = 0;
        while(cnt != amount) {
            try {
                List<Integer> lottoNums = input.readLottoNums(cnt);

                lottos.createLotto(lottoNums);
                cnt++;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void readWinningNums() {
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

    private void readBonusNumber() {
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
