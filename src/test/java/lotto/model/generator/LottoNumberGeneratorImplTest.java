package lotto.model.generator;

import lotto.util.LottoConstants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LottoNumberGeneratorImplTest {

    private final LottoNumberGeneratorImpl generator = new LottoNumberGeneratorImpl();

    @Test
    @DisplayName("번호 6개를 생성해야 한다")
    void generate_returnsSixNumbers() {
        List<Integer> numbers = generator.generate();
        assertEquals(LottoConstants.SIZE, numbers.size(), "로또 번호는 6개여야 한다.");
    }

    @Test
    @DisplayName("모든 번호가 1~45 범위 내에 있어야 한다")
    void generate_numbersWithinRange() {
        List<Integer> numbers = generator.generate();
        assertTrue(numbers.stream().allMatch(n ->
                        n >= LottoConstants.MIN && n <= LottoConstants.MAX),
                "모든 번호는 1~45 범위 내에 있어야 한다."
        );
    }

    @Test
    @DisplayName("중복된 번호가 없어야 한다")
    void generate_noDuplicates() {
        List<Integer> numbers = generator.generate();
        long distinctCount = numbers.stream().distinct().count();
        assertEquals(LottoConstants.SIZE, distinctCount, "중복된 번호가 있으면 안 된다.");
    }

    @RepeatedTest(5)
    @DisplayName("호출 시마다 다른 조합이 생성될 수 있다 (랜덤성 검증)")
    void generate_randomness() {
        List<Integer> first = generator.generate();
        List<Integer> second = generator.generate();
        assertNotEquals(first, second, "랜덤 생성이므로 두 번 호출 시 결과가 같지 않을 수 있어야 한다.");
    }
}
