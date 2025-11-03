package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LottoGeneratorTest {

    @Test
    void 로또를_발행할_수_있다() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    LottoGenerator lottoGenerator = new LottoGenerator();
                    Lotto lotto = lottoGenerator.generate();
                    assertEquals("[1, 3, 5, 7, 9, 11]", lotto.toString());
                },
                List.of(1, 3, 5, 7, 9, 11)
        );
    }
}
