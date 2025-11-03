package lotto.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoPublisherTest {
    @DisplayName("로또를 발행할 수 있다.")
    @Test
    void 로또_발행_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    Lotto lotto = LottoPublisher.publish();

                    assertThat(lotto.getNumbers().size()).isEqualTo(6);
                    assertThat(lotto.getNumbers().get(0)).isEqualTo(5);
                },
                List.of(6, 5, 7, 13, 21, 35)
        );
    }

    @DisplayName("로또가 발행될 때 정렬된 형태로 발행된다.")
    @Test
    void 로또_발행_정렬_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    Lotto lotto = LottoPublisher.publish();

                    assertThat(lotto.getNumbers().get(0)).isEqualTo(3);
                    assertThat(lotto.getNumbers().get(1)).isEqualTo(7);
                    assertThat(lotto.getNumbers().get(2)).isEqualTo(12);
                    assertThat(lotto.getNumbers().get(3)).isEqualTo(25);
                    assertThat(lotto.getNumbers().get(4)).isEqualTo(35);
                    assertThat(lotto.getNumbers().get(5)).isEqualTo(37);
                },
                List.of(35, 37, 12, 25, 7, 3)
        );
    }
}