package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto createOneLottoTicket() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoRule.LOTTO_START_NUM,
                LottoRule.LOTTO_END_NUM,
                LottoRule.LOTTO_PICK_COUNT
        );
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        return new Lotto(sortedNumbers);
    }

    private void validate(List<Integer> numbers) {
        validatePickCount(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private static void validateDuplicate(List<Integer> numbers) {
        long distinctCount = numbers.stream().distinct().count();
        if (distinctCount != LottoRule.LOTTO_PICK_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < LottoRule.LOTTO_START_NUM || number > LottoRule.LOTTO_END_NUM) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validatePickCount(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public Rank getRank(WinningNumbers winningNumbers) {
        int matchCount = (int) numbers.stream()
                .filter(winningNumbers.getSixWinNums().getNumbers()::contains)
                .count();
        boolean bonusMatch = numbers.contains(winningNumbers.getBonusNumber().getNumber());

        return Rank.from(matchCount, bonusMatch);
    }
}
