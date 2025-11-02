package lotto;


import java.util.List;


public final class LottoValidator {
    private LottoValidator() {
    }

    public static void validateSixNumbers(List<Integer> nums) {
        if (nums == null) {
            throw new IllegalArgumentException("입력이 null 입니다.");
        }
        if (nums.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
    }

    public static void validateRange(int n) {
        if (n < 1 || n > 45) {
            throw new IllegalArgumentException("로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
