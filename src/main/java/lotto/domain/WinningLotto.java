package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;

public class WinningLotto {

    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningLotto(String mainNumbersInput, String bonusNumberInput) {
        // Main numbers validation
        String[] stringNumbers = mainNumbersInput.split(",");
        if (stringNumbers.length != LottoGameRules.NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        this.numbers = parseNumbers(stringNumbers);
        validateNumberRange(this.numbers);
        validateNoDuplicateNumbers(this.numbers);

        // Bonus number validation
        this.bonusNumber = validateAndParseBonusNumber(bonusNumberInput);
        validateBonusNumberIsNotDuplicate(this.numbers, this.bonusNumber);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    public Rank calculateRank(Lotto userLotto) {
        List<Integer> userNumbers = userLotto.getNumbers();

        long matchCount = userNumbers.stream()
                .filter(this.numbers::contains)
                .count();

        boolean bonusMatch = userNumbers.contains(this.bonusNumber);

        return Rank.valueOf((int) matchCount, bonusMatch);
    }

    private List<Integer> parseNumbers(String[] stringNumbers) {
        List<Integer> parsedNumbers = new ArrayList<>();
        try {
            for (String s : stringNumbers) {
                parsedNumbers.add(Integer.parseInt(s.trim()));
            }
            return parsedNumbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private void validateNumberRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> number < LottoGameRules.MIN_NUMBER || number > LottoGameRules.MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateNoDuplicateNumbers(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    private int validateAndParseBonusNumber(String bonusNumberInput) {
        int bonus;
        try {
            bonus = Integer.parseInt(bonusNumberInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
        if (bonus < LottoGameRules.MIN_NUMBER || bonus > LottoGameRules.MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        return bonus;
    }

    private void validateBonusNumberIsNotDuplicate(List<Integer> mainNumbers, int bonusNumber) {
        if (mainNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
