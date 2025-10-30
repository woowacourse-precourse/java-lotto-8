package lotto.validator;


import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidatorTest {
    LottoValidator lottoValidator = new LottoValidator();

    @Test
    void 천원_단위() {
        assertThat(lottoValidator.checkAmountUnits(3000)).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkAmountUnits(999))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void 사용금액제한확인() {
        assertThat(lottoValidator.checkSizeOfAmount(3000)).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkSizeOfAmount(999))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> lottoValidator.checkSizeOfAmount(10_000_000))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThat(lottoValidator.checkDuplication(List.of(1, 2, 3, 4, 5, 6))).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkDuplication(List.of(1, 1, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스 번호의 중복을 확인한다.")
    void 로또번호와_보너스번호_중복을_확인한다() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        assertThat(lottoValidator.checkDuplication(numbers, 7)).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkDuplication(numbers, 1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThat(lottoValidator.checkBallNumber(List.of(1, 2, 3, 4, 5, 6))).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkBallNumber(List.of(1, 1, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

}