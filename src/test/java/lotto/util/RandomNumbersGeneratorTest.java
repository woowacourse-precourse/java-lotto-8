package lotto.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import lotto.util.NumbersGenerator;
import lotto.util.RandomNumbersGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomNumbersGeneratorTest {

    private static NumbersGenerator randomUtils = new RandomNumbersGenerator();
    private static List<Integer> lottoNumbers = randomUtils.generateRandomNumbers();

    @DisplayName("generateRandomNumbers() : 숫자 범위는 1~45까지이다.")
    @Test
    void generateRandomNumbers_lotto_success() throws Exception {
        //given
        final int min = 1;
        final int max = 45;

        //when && then
        assertTrue(lottoNumbers.stream()
                .allMatch(lottoNumber ->
                        lottoNumber >= min && lottoNumber <= max));
    }
}