package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.valid.InputValidator;
import lotto.valid.LottoNumberParser;

import java.util.List;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        return InputValidator.parsePositiveInt(line);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        return LottoNumberParser.parseLottoNumbers(line);
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        String line = Console.readLine();
        return InputValidator.parsePositiveInt(line);
    }
}
