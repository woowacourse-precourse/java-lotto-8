package lotto.io.processor;

import camp.nextstep.edu.missionutils.Console;
import lotto.io.validator.LottoInputValidator;

import java.util.Set;

public class LottoInputProcessor {

    private final LottoInputValidator inputValidator;

    public LottoInputProcessor(LottoInputValidator inputParser) {
        this.inputValidator = inputParser;
    }

    public int processPayment(){
        String paymentInput = Console.readLine();
        return inputValidator.validatePayment(paymentInput);
    }

    public Set<Integer> processUserLottoNumbers(){
        String userLottoNumbersInput = Console.readLine();
        return inputValidator.validateLottoNumbers(userLottoNumbersInput);
    }

    public int processBonusNumber(Set<Integer> myLottoNumbers){
        String bonusNumberInput = Console.readLine();
        return inputValidator.validateBonusNumber(bonusNumberInput,myLottoNumbers);
    }

}
