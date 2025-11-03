package lotto.domain;

import static lotto.helper.LottoNumberHelper.toLottoNumbers;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.helper.TestLottoFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(toLottoNumbers(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(toLottoNumbers(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource(value = {"1,true", "7,false"})
    void 존재하는_로또_번호인지_확인(int number, boolean expected) {
        Lotto lotto = TestLottoFactory.create(1, 2, 3, 4, 5, 6);

        assertThat(lotto.contains(new LottoNumber(number))).isEqualTo(expected);
    }

    @Test
    void 교집합의_당첨번호_숫자반환() {
        Lotto lotto1 = TestLottoFactory.create(1, 2, 3, 4, 5, 6);
        Lotto lotto2 = TestLottoFactory.create(1, 2, 3, 7, 8, 9);

        assertThat(lotto1.countMatches(lotto2)).isEqualTo(3);
    }
}
