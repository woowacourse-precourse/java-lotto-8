package lotto.util;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoPublisher;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoUtilTest {
    @DisplayName("사용자가 구매한 로또의 수익률을 구할 수 있다.")
    @Test
    void 사용자_구매_로또_수익률_구하기_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    List<Lotto> purchasedLottos = new ArrayList<>();

                    for (int i = 0; i < 8; i++) {
                        Lotto lotto = LottoPublisher.publish();
                        purchasedLottos.add(lotto);
                    }

                    WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

                    double rateOfReturn = LottoUtil.calculateRateOfReturn(purchasedLottos, winningLotto);

                    assertThat(rateOfReturn).isEqualTo(62.5);
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }
}