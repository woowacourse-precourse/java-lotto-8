package lotto.Controller;

import java.util.List;
import lotto.Service.Validator;
import lotto.View.LottoInput;
import lotto.Service.Validator.*;

public class LottoController {
    private LottoInput input = new LottoInput();

    public void lottoStart(){

    }

    private void readInputs(){
        int price = Validator.validatePrice(input.readPurchasePrice());
        int lottoAmount = Validator.validateAmount(price);

        List<String> lottoInput = input.readLottoNums(lottoAmount);
    }
}
