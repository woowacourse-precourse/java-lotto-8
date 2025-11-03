package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoNumberGeneratorTest {

    @Test
    @DisplayName("generateNumbersAsc()를 통해, size가 6이고, 각 요소가 중복 없이 범위가 1 ~ 45인 오름차순 Integer 리스트가 생성된다")
    void generateNumbersAsc_generate_test() {

        List<Integer> numbers = LottoNumberGenerator.generateNumbersAsc();

        assertThat(numbers.size()).isEqualTo(6);

        long uniqueNumberCount = numbers.stream().distinct().count();
        assertThat(uniqueNumberCount).isEqualTo(numbers.size());

        for (Integer number : numbers) {
            assertThat(number).isBetween(1, 45);
        }

        List<Integer> orderedNumbers = new ArrayList<>(numbers);
        orderedNumbers.sort(Integer::compareTo);
        assertThat(numbers).isEqualTo(orderedNumbers);
    }

}