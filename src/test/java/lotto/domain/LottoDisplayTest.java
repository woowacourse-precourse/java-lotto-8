package lotto.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoDisplayTest extends NsTest {
    @DisplayName("구매한 로또에 대한 정보를 출력할 수 있다.")
    @Test
    void 구매_로또_정보_출력_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    List<Lotto> purchasedLottos = new ArrayList<>();

                    for (int i = 0; i < 5; i++) {
                        Lotto lotto = LottoPublisher.publish();
                        purchasedLottos.add(lotto);
                    }

                    LottoDisplay.displayLottosNumbers(purchasedLottos);

                    assertThat(output()).contains(
                            "5개를 구매했습니다.",
                            "[1, 2, 3, 4, 5, 8]",
                            "[1, 2, 3, 4, 5, 6]",
                            "[1, 2, 3, 4, 5, 15]",
                            "[1, 2, 3, 4, 17, 21]",
                            "[1, 3, 4, 26, 28, 32]"
                    );
                },
                List.of(1, 2, 3, 4, 5, 8),
                List.of(1, 2, 3, 4, 5, 6),
                List.of(1, 2, 3, 4, 5, 15),
                List.of(1, 2, 3, 4, 17, 21),
                List.of(1, 3, 4, 26, 28, 32)
        );
    }

    @DisplayName("구매한 로또에 대한 통계를 출력할 수 있다.")
    @Test
    void 구매_로또_통계_출력_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    List<Lotto> purchasedLottos = new ArrayList<>();

                    for (int i = 0; i < 8; i++) {
                        Lotto lotto = LottoPublisher.publish();
                        purchasedLottos.add(lotto);
                    }

                    WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
                    LottoDisplay.displayLottoStatistics(purchasedLottos, winningLotto);

                    assertThat(output()).contains(
                            "3개 일치 (5,000원) - 1개",
                            "4개 일치 (50,000원) - 0개",
                            "5개 일치 (1,500,000원) - 0개",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                            "6개 일치 (2,000,000,000원) - 0개",
                            "총 수익률은 62.5%입니다."
                    );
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

    @Override
    protected void runMain() {

    }
}