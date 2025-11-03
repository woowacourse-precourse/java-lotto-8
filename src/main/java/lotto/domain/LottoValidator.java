package lotto.domain;

import java.util.HashSet;
import java.util.List;

import static lotto.domain.constant.LottoConfig.LOTTO_SIZE;
import static lotto.domain.constant.LottoConfig.MAXIMUM_LOTTO_NUMBER;
import static lotto.domain.constant.LottoConfig.MINIMUM_LOTTO_NUMBER;
import static lotto.exception.ErrorMessage.DUPLICATED_LOTTO_NUMBER;
import static lotto.exception.ErrorMessage.INVALID_LOTTO_NUMBER_RANGE;
import static lotto.exception.ErrorMessage.INVALID_LOTTO_SIZE;

/**
 * 번호의 유효성을 검증한다.
 */
public class LottoValidator {

    private LottoValidator() {
        throw new AssertionError("유틸리티 클래스는 인스턴스화할 수 없습니다.");
    }

    /**
     * 로또 번호들의 유효성을 검증한다.
     *
     * @param numbers 검증할 숫자 목록
     * @throws IllegalArgumentException 유효하지 않은 숫자 발견시 예외 처리
     */
    public static void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateNumberRange(numbers);
        validateDuplicates(numbers);
    }

    /**
     * 로또 번호 개수가 6개인지 체크한다.
     *
     * @param numbers 체크할 숫자 목록
     * @throws IllegalArgumentException 숫자가 6개가 아닌 경우 예외 처리
     */
    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE);
        }
    }

    /**
     * 로또 번호들이 1이상 45이하 범위에 있는지 체크한다.
     *
     * @param numbers 체크할 숫자 목록
     * @throws IllegalArgumentException 범위 밖 숫자가 있는 경우 예외 처리
     */
    private static void validateNumberRange(List<Integer> numbers) {
        if (hasNumberOutOfRange(numbers)) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE);
        }
    }

    /**
     * 범위 밖 숫자가 있는지 확인한다.
     *
     * @param numbers 확인할 숫자 목록
     * @return 범위를 벗어난 숫자가 있으면 true, 없으면 false 반환
     */
    private static boolean hasNumberOutOfRange(List<Integer> numbers) {
        return numbers.stream()
                      .anyMatch(LottoValidator::isOutOfRange);
    }

    /**
     * 숫자가 범위(1~45)를 벗어났는지 확인한다.
     *
     * @param number 확인할 숫자
     * @return 범위를 벗어났으면 true, 정상 범위면 false 반환
     */
    private static boolean isOutOfRange(int number) {
        return number < MINIMUM_LOTTO_NUMBER || number > MAXIMUM_LOTTO_NUMBER;
    }

    /**
     * 중복된 로또 번호가 있는지 체크한다.
     *
     * @param numbers 검증할 숫자 목록
     * @throws IllegalArgumentException 중복된 숫자가 있는 경우 예외 처리
     */
    private static void validateDuplicates(List<Integer> numbers) {
        if (hasDuplicatedNumber(numbers)) {
            throw new IllegalArgumentException(DUPLICATED_LOTTO_NUMBER);
        }
    }

    /**
     * 중복된 숫자가 있는지 확인한다.
     *
     * @param numbers 확인할 숫자 목록
     * @return 중복된 숫자가 있으면 true, 없으면 false 반환
     */
    private static boolean hasDuplicatedNumber(List<Integer> numbers) {
        return numbers.size() != new HashSet<>(numbers).size();
    }
}
