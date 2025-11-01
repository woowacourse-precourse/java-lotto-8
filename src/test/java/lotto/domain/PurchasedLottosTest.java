package lotto.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PurchasedLottosTest {

    @Test
    @DisplayName("로또들의 올바른 생성")
    void shouldGenerateValidLottos() {

        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    PurchaseAmount purchaseAmount = new PurchaseAmount("3000");
                    PurchasedLottos purchasedLottos = new PurchasedLottos(purchaseAmount);
                    Assertions.assertThat(purchasedLottos.getPurchasedLottos().get(0).getLottoNumbers())
                            .isEqualTo(List.of(8, 21, 41, 42, 43, 44));
                    Assertions.assertThat(purchasedLottos.getPurchasedLottos().get(1).getLottoNumbers())
                            .isEqualTo(List.of(5, 9, 12, 13, 29, 42));
                    Assertions.assertThat(purchasedLottos.getPurchasedLottos().get(2).getLottoNumbers())
                            .isEqualTo(List.of(3, 6, 9, 12, 15, 18));

                },
                List.of(21, 8, 44, 41, 42, 43),
                List.of(5, 9, 12, 42, 13, 29),
                List.of(3, 6, 9, 12, 15, 18)
        );
    }

}
