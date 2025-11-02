package lotto.view;

import static lotto.util.ListUtil.parsedNumbers;
import static lotto.util.ListUtil.splitWithDelimiter;
import static lotto.validator.LottoValidator.validateDuplicatedLottoNumber;
import static lotto.validator.LottoValidator.validateLottoCount;
import static lotto.validator.LottoValidator.validateRangeOfLottoNumber;
import static lotto.validator.NumberValidator.validateNumerical;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.validator.LottoValidator;

public class InputView {
    private final String moneyInputMessage = "구입금액을 입력해 주세요.";
    private final String lottoNumbersInputMessage = "당첨 번호를 입력해 주세요.";
    private final String bonusNumberInputMessage = "보너스 번호를 입력해 주세요.";

    public int getMoney() {
        System.out.println(moneyInputMessage);
        String input = Console.readLine();

        validateNumerical(input);

        return Integer.parseInt(input);
    }

    public List<Integer> getLottoNumbers() {
        System.out.println(lottoNumbersInputMessage);
        String input = Console.readLine();

        List<String> splits = splitWithDelimiter(input, ",");
        List<Integer> lottoNumbers = parsedNumbers(splits);

        validateLottoNumbers(lottoNumbers);
        return lottoNumbers;
    }

    public int getBonusNumbers() {
        System.out.println(bonusNumberInputMessage);
        String input = Console.readLine();

        validateNumerical(input);

        int bonusNumber = Integer.parseInt(input);
        validateRangeOfLottoNumber(bonusNumber);

        return bonusNumber;
    }

    private void validateLottoNumbers(List<Integer> lottoNumbers) {
        validateLottoCount(lottoNumbers.size());

        lottoNumbers.forEach(LottoValidator::validateRangeOfLottoNumber);

        validateDuplicatedLottoNumber(lottoNumbers);
    }
}
