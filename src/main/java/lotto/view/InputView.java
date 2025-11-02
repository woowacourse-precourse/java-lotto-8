package lotto.view;

import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;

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
            throw new IllegalArgumentException();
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
                    throw new IllegalArgumentException("유효하지 않은 로또 번호 입니다.");
                }).toList();

        int filteredSize = (int) lottoNumbers.stream()
                .filter(number -> number <= MAXIMUM_NUMBER && number >= MINIMUM_NUMBER)
                .distinct()
                .count();

        if (lottoNumbers.size() != filteredSize) {
            throw new IllegalArgumentException("유효하지 않은 로또 범위 입니다.");
        }
        return lottoNumbers;
    }

    public int getBonusNumbers() {
        System.out.println(bonusNumberInputMessage);
        String input = Console.readLine();

        boolean isNumericString = Pattern.matches("^[1-9]\\d*$", input);

        if (!isNumericString) {
            throw new IllegalArgumentException();
        }

        int money = Integer.parseInt(input);
        if (money > MAXIMUM_NUMBER || money < MINIMUM_NUMBER) {
            throw new IllegalArgumentException();
        }
        return money;
    }
}
