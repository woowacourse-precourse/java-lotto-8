package lotto;

import lotto.exception.LottoErrorType;
import lotto.model.Lotto;
import lotto.model.LottoNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7))).isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5))).isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("로또 번호가 정상적으로 생성되고 정렬된다")
    void createLotto_success() {
        Lotto lotto = new Lotto(List.of(8, 3, 5, 1, 10, 7));

        List<Integer> expected = List.of(1, 3, 5, 7, 8, 10);
        assertEquals(expected, lotto.getNumbers());
    }

    @Test
    @DisplayName("로또 번호에 중복된 값이 있을 경우 예외 발생")
    void createLotto_duplicateNumbers() {
        assertThrows(LottoErrorType.LOTTO_SIZE_EXCEPTION.makeException().getClass(),
                () -> new Lotto(List.of(1, 2, 3, 3, 4, 5)));
    }

    @Test
    @DisplayName("두 로또 간의 동일한 숫자 개수를 반환한다")
    void getSameNumberCount_success() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(4, 5, 6, 7, 8, 9));

        int result = lotto1.getSameNumberCount(lotto2);

        assertEquals(3, result);
    }

    @Test
    @DisplayName("로또가 특정 번호를 포함하는지 확인한다")
    void hasNumber_success() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoNumber one = new LottoNumber(1);
        LottoNumber two = new LottoNumber(2);
        LottoNumber three = new LottoNumber(3);
        LottoNumber four = new LottoNumber(4);
        LottoNumber five = new LottoNumber(5);
        LottoNumber six = new LottoNumber(6);

        assertTrue(lotto.hasNumber(one));
        assertTrue(lotto.hasNumber(two));
        assertTrue(lotto.hasNumber(three));
        assertTrue(lotto.hasNumber(four));
        assertTrue(lotto.hasNumber(five));
        assertTrue(lotto.hasNumber(six));
    }

    @Test
    @DisplayName("toString은 정렬된 숫자 리스트를 문자열로 반환한다")
    void toString_returnsSortedListString() {
        Lotto lotto = new Lotto(List.of(6, 1, 3, 2, 4, 5));

        assertEquals("[1, 2, 3, 4, 5, 6]", lotto.toString());
    }
}
