package lotto.presentation.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.LottoNumber;
import lotto.exception.InvalidNumberInputException;
import lotto.exception.LottoNumberOutOfRangeException;
import lotto.util.InputParser;
import lotto.util.LottoNumberConvertor;
import lotto.util.StringUtils;

public class InputView {

    private static final String BOUNDER_NUBMER_INPUT_MESSAGE = "보너스 번호를 입력해 주세요.";
    private static final String WINNING_LOTTO_INPUT_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String AMOUNT_INPUT_MESSAGE = "구입금액을 입력해 주세요.";

    private InputView() {
    }

    public static int readAmount() {
        System.out.println(AMOUNT_INPUT_MESSAGE);
        String input = Console.readLine();
        return InputParser.toInt(input);
    }

    public static List<LottoNumber> readWinningLottoNumbers() throws InvalidNumberInputException {
        System.out.println(WINNING_LOTTO_INPUT_MESSAGE);
        String input = Console.readLine();
        List<Integer> numbers = InputParser.toInts(StringUtils.split(input));
        return LottoNumberConvertor.toLottoNumbers(numbers);
    }

    public static int readBounderNumber() throws InvalidNumberInputException {
        System.out.println(BOUNDER_NUBMER_INPUT_MESSAGE);
        String input = Console.readLine();
        return InputParser.toInt(input);
    }
}
