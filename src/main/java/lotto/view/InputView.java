package lotto.view;

import static lotto.constants.LottoConstant.LOTTO_NUMBER_COUNT;
import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;
import static lotto.exception.LottoErrorMessage.BONUS_NUMBER_IS_NUMBER_TYPE;
import static lotto.exception.LottoErrorMessage.BONUS_NUMBER_OUT_OF_RANGE;
import static lotto.exception.LottoErrorMessage.DUPLICATED_LOTTO_NUMBER;
import static lotto.exception.LottoErrorMessage.INVALID_LOTTO_SIZE;
import static lotto.exception.LottoErrorMessage.LOTTO_NUMBER_IS_NUMBER_TYPE;
import static lotto.exception.LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE;
import static lotto.exception.LottoErrorMessage.MONEY_IS_NUMBER_TYPE;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class InputView {
    private final String moneyInputMessage = "구입금액을 입력해 주세요.";
    private final String lottoNumbersInputMessage = "당첨 번호를 입력해 주세요.";
    private final String bonusNumberInputMessage = "보너스 번호를 입력해 주세요.";

    public int getMoney() {
        System.out.println(moneyInputMessage);
        String input = Console.readLine();

        boolean isNumericString = Pattern.matches("^[1-9]\\d*$", input);

        if (!isNumericString) {
            throw new IllegalArgumentException(MONEY_IS_NUMBER_TYPE.getMessage());
        }
        return Integer.parseInt(input);
    }

    public List<Integer> getLottoNumbers() {
        System.out.println(lottoNumbersInputMessage);
        String input = Console.readLine();

        List<String> splitedInput = Arrays.stream(input.split(",")).toList();

        List<Integer> lottoNumbers = splitedInput.stream()
                .map(number -> {
                    if (Pattern.matches("^[1-9]\\d*$", number)) {
                        return Integer.parseInt(number);
                    }
                    throw new IllegalArgumentException(LOTTO_NUMBER_IS_NUMBER_TYPE.getMessage());
                }).toList();
        if (lottoNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE.getMessage());
        }

        int filteredSize = (int) lottoNumbers.stream()
                .filter(number -> number <= MAXIMUM_NUMBER && number >= MINIMUM_NUMBER)
                .count();
        if (filteredSize != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
        }

        int distinctSize = (int) lottoNumbers.stream()
                .distinct()
                .count();
        if (distinctSize != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(DUPLICATED_LOTTO_NUMBER.getMessage());
        }

        return lottoNumbers;
    }

    public int getBonusNumbers() {
        System.out.println(bonusNumberInputMessage);
        String input = Console.readLine();

        boolean isNumericString = Pattern.matches("^[1-9]\\d*$", input);

        if (!isNumericString) {
            throw new IllegalArgumentException(BONUS_NUMBER_IS_NUMBER_TYPE.getMessage());
        }

        int money = Integer.parseInt(input);
        if (money > MAXIMUM_NUMBER || money < MINIMUM_NUMBER) {
            throw new IllegalArgumentException(BONUS_NUMBER_OUT_OF_RANGE.getMessage());
        }
        return money;
    }
}
