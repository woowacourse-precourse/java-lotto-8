package lotto.domain.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class WinningNumbers {
    private static final int REQUIRED_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private static final String MSG_SIZE = "당첨 번호는 정확히 6개여야 합니다.";
    private static final String MSG_RANGE = "당첨 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_DUPLICATE = "당첨 번호는 중복될 수 없습니다.";
    private static final String MSG_BONUS_RANGE = "보너스 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_BONUS_DUP = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    // ✅ 인스턴스 필드 추가 금지: numbers, bonus만 유지
    private final List<Integer> numbers; // 정렬된 불변 리스트
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        requireSize(numbers);
        this.numbers = toValidatedImmutableSorted(numbers);
        this.bonus = requireValidBonus(bonus, this.numbers);
    }

    public static WinningNumbers of(List<Integer> numbers, int bonus) {
        return new WinningNumbers(numbers, bonus);
    }

    private void requireSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException(MSG_SIZE);
        }
    }

    /** 전달된 목록을 검증(범위/중복) 후 정렬·불변으로 고정 */
    private List<Integer> toValidatedImmutableSorted(List<Integer> source) {
        List<Integer> copy = new ArrayList<>(source);
        Set<Integer> seen = new HashSet<>();
        for (Integer n : copy) {
            if (n == null || isOutOfRange(n)) {
                throw new IllegalArgumentException(MSG_RANGE);
            }
            if (!seen.add(n)) {
                throw new IllegalArgumentException(MSG_DUPLICATE);
            }
        }
        copy.sort(Comparator.naturalOrder());
        return List.copyOf(copy);
    }

    private int requireValidBonus(int bonus, List<Integer> validatedSorted) {
        if (isOutOfRange(bonus)) {
            throw new IllegalArgumentException(MSG_BONUS_RANGE);
        }
        if (validatedSorted.contains(bonus)) {
            throw new IllegalArgumentException(MSG_BONUS_DUP);
        }
        return bonus;
    }

    private boolean isOutOfRange(int n) {
        return n < MIN || n > MAX;
    }

    /** 당첨 6개: 오름차순 정렬된 불변 리스트 뷰(외부 수정 불가) */
    public List<Integer> numbersView() {
        return numbers; // List.copyOf로 이미 불변
    }

    /** 보너스 번호 */
    public int bonus() {
        return bonus;
    }
}