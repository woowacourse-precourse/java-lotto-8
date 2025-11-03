package lotto.validator;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidatorTest {
    LottoValidator lottoValidator = new LottoValidator();

    @Test
    void 천원_단위() {
        assertThatThrownBy(() -> lottoValidator.checkAmountUnits(999))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void 사용금액제한확인() {
        assertThatThrownBy(() -> lottoValidator.checkSizeOfAmount(999))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> lottoValidator.checkSizeOfAmount(10_000_000))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> lottoValidator.checkDuplication(numbers, 1))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoValidator.checkBallNumber(List.of(1, 1, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

}