package lotto.Controller;

import java.util.List;
import lotto.Service.Validator;
import lotto.View.LottoInput;
import lotto.Service.NewLotto;

public class LottoController {
    private LottoInput input = new LottoInput();
    private NewLotto lottos = new NewLotto();

    public void lottoStart() {
        readInputs();
    }

    private void readInputs() {
        int lottoAmount;

        lottoAmount = readPriceAmount();
        readLottoNums(lottoAmount);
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

    private void readLottoNums(int amount){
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
}
