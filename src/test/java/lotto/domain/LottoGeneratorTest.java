package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.Assertions;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoGeneratorTest {

    @DisplayName("랜덤 번호로 로또 발급하기")
    @Test
    void 랜덤_번호로_로또_발급하기() {
        Money money = new Money(2000);
        LottoGenerator lottoGenerator = new LottoGenerator(money);

        List<Lotto> lottos = new ArrayList<>();

        Assertions.assertRandomUniqueNumbersInRangeTest(
                () -> {
                    lottos.addAll(lottoGenerator.generateRandomLottos());
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38)
        );

        assertThat(lottos).hasSize(2);
        assertThat(lottos).extracting("numbers")
                .containsExactly(
                        List.of(8, 21, 23, 41, 42, 43),
                        List.of(3, 5, 11, 16, 32, 38)
                );
    }
}
