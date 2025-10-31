package lotto.presentation.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.LottoNumber;
import lotto.exception.InvalidNumberInputException;
import lotto.util.InputParser;
import lotto.util.LottoNumberConvertor;
import lotto.util.StringUtils;

public class InputView {

    private InputView() {
    }

    public static int readAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return InputParser.toInt(input);
    }

    public static List<LottoNumber> readWinningLottoNumbers() throws InvalidNumberInputException {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        List<Integer> numbers = InputParser.toInts(StringUtils.split(input));
        return LottoNumberConvertor.toLottoNumbers(numbers);
    }
}
