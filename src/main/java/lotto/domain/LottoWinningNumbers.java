package lotto.domain;

import java.util.List;

import static lotto.exception.ErrorMessage.DUPLICATED_BONUS_NUMBER;

/**
 * 로또 당첨번호를 나타낸다.
 * 당첨번호 6개와 보너스번호 1개로 구성된다.
 */
public class LottoWinningNumbers {

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    private LottoWinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = List.copyOf(winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    /**
     * 당첨번호 6개와 보너스번호 1개로 객체 생성한다.
     *
     * @param winningNumbers 당첨번호 6개
     * @param bonusNumber    보너스번호 1개
     * @return 새 LottoWinningNumbers 인스턴스
     * @throws IllegalArgumentException 당첨번호 유효하지 않은 경우 예외 처리
     * @throws IllegalArgumentException 보너스번호가 당첨번호와 중복이면 예외 처리
     */
    public static LottoWinningNumbers of(List<Integer> winningNumbers, int bonusNumber) {
        LottoValidator.validate(winningNumbers);
        validateBonusNumber(winningNumbers, bonusNumber);
        return new LottoWinningNumbers(winningNumbers, bonusNumber);
    }

    /**
     * 보너스번호가 당첨번호와 중복되지 않는지 검증한다.
     *
     * @param winningNumbers 당첨번호 목록
     * @param bonusNumber    보너스번호
     * @throws IllegalArgumentException 보너스번호가 당첨번호와 중복되는 경우 예외 처리
     */
    private static void validateBonusNumber(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATED_BONUS_NUMBER);
        }
    }

    /**
     * 구매한 로또에서 당첨번호와 일치하는 개수 센다.
     *
     * @param lotto 비교할 로또(구매한 것)
     * @return 일치하는 번호 개수
     */
    public int countMatchingNumbers(Lotto lotto) {
        return (int) winningNumbers.stream()
                                   .filter(lotto::hasNumber)
                                   .count();
    }

    /**
     * 보너스 번호 반환한다.
     *
     * @return 보너스 번호
     */
    public int getBonusNumber() {
        return bonusNumber;
    }
}
