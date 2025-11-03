package lotto.domain;

import java.util.Arrays;
import java.util.List;

public class Lotto {
    private static final int LOTTOBALL_PER_TICKET = 6;

    private final List<LottoBall> numbers;

    public Lotto(List<LottoBall> numbers) {
        validateLength(numbers);
        validateDuplicateNumber(numbers);
        this.numbers = numbers;
    }

    public static Lotto ofBalls(List<LottoBall> balls) {
        return new Lotto(balls);
    }

    public static Lotto ofInts(int... ints) {
        return ofBalls(Arrays.stream(ints)
                .mapToObj(LottoBall::new)
                .toList());
    }

    private static void validateLength(List<LottoBall> numbers) {
        if (numbers.size() != LOTTOBALL_PER_TICKET) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private static void validateDuplicateNumber(List<LottoBall> numbers) {
        final long distinctCount = numbers.stream()
                .distinct()
                .count();

        if (distinctCount != LOTTOBALL_PER_TICKET) {
            throw new IllegalArgumentException("[ERROR] 로또 번호 중 중복된 숫자가 있습니다.");
        }
    }

    public boolean contains(LottoBall otherLottoNumber) {
        return numbers.contains(otherLottoNumber);
    }

    public List<LottoBall> getNumbers() {
        return numbers;
    }

}
