package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;

public class Lotto {
    private final List<LottoNumber> numbers;

    private Lotto(List<LottoNumber> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto generate() {
        List<LottoNumber> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6).stream()
                .map(LottoNumber::from)
                .toList();

        return new Lotto(numbers);
    }

    public static Lotto from(List<LottoNumber> numbers) {
        return new Lotto(numbers);
    }

    public static Lotto from(String input) {
        try {
            List<LottoNumber> lottoNumbers = Arrays.stream(input.split(",", -1))
                    .map(Integer::parseInt)
                    .map(LottoNumber::from)
                    .toList();

            return new Lotto(lottoNumbers);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력해야 합니다.", e);
        }
    }

    public List<LottoNumber> getNumbers() {
        return List.copyOf(numbers);
    }

    private void validate(List<LottoNumber> numbers) {
        validateNumberCount(numbers);
        validateUniqueNumbers(numbers);
    }

    private void validateNumberCount(List<LottoNumber> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
    }

    private void validateUniqueNumbers(List<LottoNumber> numbers) {
        if (numbers.size() != numbers.stream().distinct().count()) {
            throw new IllegalArgumentException("로또 번호는 중복일 수 없습니다.");
        }
    }
}
