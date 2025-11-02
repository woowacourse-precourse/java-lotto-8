package lotto.strategy;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RandomNumberGeneratorTest {

    @DisplayName("랜덤 숫자 6개를 List에 담아 반환한다.")
    @Test
    void generate_randomNumber() {
        RandomNumberGenerator randomNumberGenerator = new RandomNumberGenerator();
        List<Integer> numbers = randomNumberGenerator.purchaseLotto();

        Assertions.assertThat(numbers).hasSize(6);
        Assertions.assertThat(numbers).doesNotHaveDuplicates();
        Assertions.assertThat(numbers).allMatch(number -> number >= 1 && number <= 45);
    }

}
