package lotto.io;

import camp.nextstep.edu.missionutils.Console;
import lotto.io.parser.LottoInputParser;

public class LottoInputProcessor {

    private final LottoInputParser inputParser;

    public LottoInputProcessor(LottoInputParser inputParser) {
        this.inputParser = inputParser;
    }

    public int processPayment(String message){
        String paymentInput = Console.readLine();
        return inputParser.parsePayment(paymentInput);
    }

}
