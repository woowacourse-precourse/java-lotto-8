package lotto;

import lotto.domain.Lotto;
import lotto.domain.generator.RandomNumberGenerator;
import lotto.domain.generator.NumberGenerator;
import lotto.domain.generator.ManualNumberGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class LottoTest {
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_SIZE = 6;
    private static final int EXTERNAL_MODIFIED_NUMBER = 45;
    private static final List<Integer> LOTTO_NUMBERS_SIZE_IS_SIX_VALID = List.of(1, 2, 3, 4, 5, 6);
    private static final List<Integer> LOTTO_NUMBERS_IN_RANGE_ONE_TO_FORTYFIVE_VALID = List.of(5, 10, 15, 20, 25, 30);
    private static final List<Integer> LOTTO_NUMBERS_UNSORTED_INPUT_VALID = List.of(5, 45, 10, 40, 20, 35);
    private static final List<Integer> LOTTO_NUMBERS_SIZE_IS_LESS_THAN_SIX_INVALID = List.of(1, 2, 3, 4, 5);

    // 예외 케이스
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개 미만이면 예외가 발생한다.")
    void lottoNumbers_lessThanSix_throwsException() {
        // When / Then
        assertThatThrownBy(() -> new Lotto(LOTTO_NUMBERS_SIZE_IS_LESS_THAN_SIX_INVALID)).
                isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또는 생성 이후 외부 리스트 변경의 영향을 받지 않는다.")
    void lottoNumbers_modifiedExternally_isNotAffected() {
        // Given
        List<Integer> original = new ArrayList<>(LOTTO_NUMBERS_SIZE_IS_SIX_VALID);
        Lotto lotto = new Lotto(original);
        // When
        original.add(EXTERNAL_MODIFIED_NUMBER);
        // Then
        assertThat(lotto.getNumbers())
                .hasSize(LOTTO_NUMBER_SIZE)
                .containsExactlyElementsOf(LOTTO_NUMBERS_SIZE_IS_SIX_VALID);
    }

    // 정상 케이스
    @Test
    @DisplayName("로또 번호는 6개여야 한다.")
    void lottoNumbers_sizeIsSix_isValid() {
        // Given
        Lotto lotto = new Lotto(LOTTO_NUMBERS_SIZE_IS_SIX_VALID);
        // When / Then
        assertThat(lotto.getNumbers()).hasSize(LOTTO_NUMBER_SIZE);
    }

    @Test
    @DisplayName("로또 번호는 1부터 45사이여야 한다.")
    void lottoNumbers_inRangeOneToFortyFive_isValid() {
        // Given
        Lotto lotto = new Lotto(LOTTO_NUMBERS_IN_RANGE_ONE_TO_FORTYFIVE_VALID);
        // When / Then
        assertThat(lotto.getNumbers())
                .allSatisfy(number -> assertThat(number)
                        .isBetween(LOTTO_NUMBER_MIN, LOTTO_NUMBER_MAX));
    }

    @Test
    @DisplayName("로또 번호는 오름차순으로 정렬되어 저장된다.")
    void lottoNumbers_numbersSorted_isValid() {
        // Given
        List<Integer> sorted = new ArrayList<>(LOTTO_NUMBERS_UNSORTED_INPUT_VALID);
        // When
        Lotto lotto = new Lotto(List.copyOf(sorted));
        sorted.sort(Comparator.naturalOrder());
        // Then
        assertThat(lotto.getNumbers())
                .containsExactlyElementsOf(sorted);
    }
}