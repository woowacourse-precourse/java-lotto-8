package lotto.io.processor;

import camp.nextstep.edu.missionutils.Console;
import lotto.io.parser.LottoInputParser;

import java.util.Set;

public class LottoInputProcessor {

    private final LottoInputParser inputParser;

    public LottoInputProcessor(LottoInputParser inputParser) {
        this.inputParser = inputParser;
    }

    public int processPayment(){
        String paymentInput = Console.readLine();
        return inputParser.parsePayment(paymentInput);
    }

    public Set<Integer> processUserLottoNumbers(){
        String userLottoNumbersInput = Console.readLine();
        return inputParser.parseLottoNumbers(userLottoNumbersInput);
    }

    public int processBonusNumber(){
        String bonusNumberInput = Console.readLine();
        return inputParser.parseBonusNumber(bonusNumberInput);
    }

}
