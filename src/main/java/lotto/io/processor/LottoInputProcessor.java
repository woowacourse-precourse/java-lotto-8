package lotto.io.processor;

import camp.nextstep.edu.missionutils.Console;
import lotto.io.validator.LottoInputValidator;

import java.util.Set;

public class LottoInputProcessor {

    private final LottoInputValidator inputVlidator;

    public LottoInputProcessor(LottoInputValidator inputParser) {
        this.inputVlidator = inputParser;
    }

    public int processPayment(){
        String paymentInput = Console.readLine();
        return inputVlidator.validatePayment(paymentInput);
    }

    public Set<Integer> processUserLottoNumbers(){
        String userLottoNumbersInput = Console.readLine();
        return inputVlidator.validateLottoNumbers(userLottoNumbersInput);
    }

    public int processBonusNumber(Set<Integer> myLottoNumbers){
        String bonusNumberInput = Console.readLine();
        return inputVlidator.validateBonusNumber(bonusNumberInput,myLottoNumbers);
    }

}
