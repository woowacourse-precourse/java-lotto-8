package lotto.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrizeNumbersTest {

    @Test
    void 당첨번호_정상_생성_테스트() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // when, then
        assertDoesNotThrow(() -> new PrizeNumbers(numbers));
    }

    @Test
    void 당첨번호_개수가_6개를_넘어가면_예외_테스트() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

        // when, then
        assertThatThrownBy(() -> new PrizeNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호_개수가_6개_미만이면_예외_테스트() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // when, then
        assertThatThrownBy(() -> new PrizeNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호_정상_추가_테스트() {
        // given
        PrizeNumbers prizeNumbers = new PrizeNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when, then
        assertDoesNotThrow(() -> prizeNumbers.addBonusNumber(7));
    }

    @Test
    void 보너스_번호_추가_예외_테스트() {
        // given
        PrizeNumbers prizeNumbers = new PrizeNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when, then
        assertThatThrownBy(() -> prizeNumbers.addBonusNumber(6))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
