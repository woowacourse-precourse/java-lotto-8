package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoValidatorTest {
    @Test
    void sortNumbers() {
        List<Integer> unsortedNumbers = List.of(45, 1, 23, 7, 15, 3);
        List<Integer> sortedNumbers = LottoValidator.sortNumbers(unsortedNumbers);
        assertThat(sortedNumbers).isEqualTo(List.of(1, 3, 7, 15, 23, 45));
    }
}
