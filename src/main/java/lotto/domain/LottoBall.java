package lotto.domain;


import java.util.Objects;

public class LottoBall {

    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private final int number;

    public LottoBall(final int number) {
        validateRange(number);
        this.number = number;
    }

    public static LottoBall of(final int amount) {
        return new LottoBall(amount);
    }

    public static LottoBall parse(final String input) {
        String trimmedLottoBall = validateNonBlank(input);
        validateDigits(trimmedLottoBall);
        return of(parseInt(trimmedLottoBall));
    }

    private static String validateNonBlank(final String lottoBall) {
        if (lottoBall == null || lottoBall.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 로또 공은 비어있거나 공백일 수 없습니다.");
        }
        return lottoBall.strip();
    }

    private static void validateDigits(final String lottoBall) {
        if (!lottoBall.chars()
                .allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("[ERROR] 로또 공은 문자를 입력할 수 없습니다.");
        }
    }

    private void validateRange(final int lottoBall) {
        if (lottoBall < MIN_LOTTO_NUMBER || lottoBall > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 공은 1~45 사이의 숫자만 가능합니다.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LottoBall lottoBall = (LottoBall) o;
        return number == lottoBall.number;
    }

    private static int parseInt(String amount) {
        return Integer.parseInt(amount);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }

    public int getNumber() {
        return number;
    }
}
