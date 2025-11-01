package lotto.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.BonusNumber;
import lotto.util.IntegerParseUtils;

public class BonusNumberReader implements InputReader<BonusNumber> {

    @Override
    public BonusNumber read() {

        printInputMessage();
        String input = readInput();
        int value = IntegerParseUtils.parseInt(input);

        return BonusNumber.of(value);
    }

    private void printInputMessage() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    private String readInput() {
        return Console.readLine();
    }
}
