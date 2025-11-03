package lotto.io;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.LottoConstant;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputReader {

    public int readPurchaseAmount() {
        String input = Console.readLine().replaceAll(" ", "");
        int amount = parseInteger(input);
        validatePurchaseAmount(amount);
        return amount;
    }

    public List<Integer> readWinningNumbers() {
        String input = Console.readLine().replaceAll(" ", "");
        String[] parts = input.split(",");
        validatePartsCount(parts);
        List<Integer> numbers = parseNumbers(parts);
        validateWinningNumbers(numbers);
        return numbers;
    }

    public int readBonusNumber(List<Integer> winningNumbers) {
        String input = Console.readLine().replaceAll(" ", "");
        int bonusNumber = parseInteger(input);
        validateBonusNumber(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    private void validatePartsCount(String[] parts) {
        if (parts.length != LottoConstant.LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개의 숫자여야 합니다.");
        }
    }

    private List<Integer> parseNumbers(String[] parts) {
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            int number = parseInteger(part);
            numbers.add(number);
        }
        return numbers;
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력 값은 숫자여야 합니다.");
        }
    }

    private void validateWinningNumbers(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }

        for (Integer number : numbers) {
            if (number < LottoConstant.MIN_NUMBER || number > LottoConstant.MAX_NUMBER) {
                throw new IllegalArgumentException(
                    "[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다."
                );
            }
        }
    }

    private void validatePurchaseAmount(int amount) {
        if (amount < LottoConstant.LOTTO_PRICE || amount % LottoConstant.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.");
        }
    }

    private void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
        if (bonusNumber < LottoConstant.MIN_NUMBER || bonusNumber > LottoConstant.MAX_NUMBER) {
            throw new IllegalArgumentException(
                "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."
            );
        }
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(
                "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
            );
        }
    }
}
