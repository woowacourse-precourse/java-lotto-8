package lotto.service.issuer;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class LottoNumberGeneratorTest {

    private final LottoNumberGenerator generator = new LottoNumberGenerator();

    @Test
    void 반환하는_숫자는_6개이다() {
        List<Integer> outputs = generator.generateRandomLottoNumbers();
        Assertions.assertEquals(6, outputs.size());
    }

    @Test
    void 범위가_1_45_사이인_숫자만을_반환한다() {
        List<Integer> outputs = generator.generateRandomLottoNumbers();
        outputs.forEach(
                number -> Assertions.assertTrue(number > 0 && number < 46)
        );
    }

    @Test
    void 각_숫자는_유일하다() {
        List<Integer> outputs = generator.generateRandomLottoNumbers();
        Set<Integer> uniqueNumbers = new HashSet<>(outputs);

        Assertions.assertEquals(6, uniqueNumbers.size());
    }
}