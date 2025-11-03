package lotto.view;

import static lotto.validator.NumberValidator.validateNumerical;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.Set;
import lotto.util.ListUtil;
import lotto.validator.LottoValidator;

public class InputView {
    private static final String MONEY_INPUT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String LOTTO_NUMBERS_INPUT_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_INPUT_MESSAGE = "보너스 번호를 입력해 주세요.";

    public int getMoney() {
        while (true) {
            System.out.println(MONEY_INPUT_MESSAGE);
            try {
                String input = Console.readLine();

                validateNumerical(input);

                int money = Integer.parseInt(input);
                LottoValidator.isValidatePurchasingMoney(money);

                return money;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Integer> getLottoNumbers() {
        while (true) {
            try {
                System.out.println(LOTTO_NUMBERS_INPUT_MESSAGE);
                String input = Console.readLine();

                List<String> splits = ListUtil.splitWithDelimiter(input, ",");
                List<Integer> lottoNumbers = ListUtil.parsedNumbers(splits);

                validateLottoNumbers(lottoNumbers);
                return lottoNumbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int getBonusNumbers(Set<Integer> lottoNumbers) {
        while (true) {
            try {
                System.out.println(BONUS_NUMBER_INPUT_MESSAGE);
                String input = Console.readLine();

                validateNumerical(input);

                int bonusNumber = Integer.parseInt(input);
                LottoValidator.validateRangeOfLottoNumber(bonusNumber);
                LottoValidator.validateDuplicatedBonusNumber(bonusNumber, lottoNumbers);

                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateLottoNumbers(List<Integer> lottoNumbers) {
        LottoValidator.validateLottoCount(lottoNumbers.size());

        LottoValidator.validateRangeOfLottoNumbers(lottoNumbers);

        LottoValidator.validateDuplicatedLottoNumber(lottoNumbers);
    }
}
