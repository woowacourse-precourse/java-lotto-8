package lotto.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchasePrice;
import lotto.util.IntegerParseUtils;

public class PurchasePriceReader implements InputReader<PurchasePrice> {

    private static final String INPUT_MESSAGE = "구입금액을 입력해 주세요.";

    @Override
    public PurchasePrice read() {

        printInputMessage();
        String input = readInput();
        int value = IntegerParseUtils.parseInt(input);

        return PurchasePrice.of(value);
    }

    private void printInputMessage() {
        System.out.println(INPUT_MESSAGE);
    }

    private String readInput() {
        return Console.readLine();
    }
}
