package lotto.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("사용자가 구매한 로또의 순위를 구할 수 있다.")
    @Test
    void 사용자_구매_로또_순위_구하기_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    for (int i = 1; i <= 5; i++) {
                        Lotto lotto = LottoPublisher.publish();
                        WinningLotto winningLotto = new WinningLotto(List.of(1, 3, 4, 5, 8, 2), 6);

                        Integer rank = lotto.calculateRank(winningLotto);

                        assertThat(rank).isEqualTo(i);
                    }
                },
                List.of(1, 3, 4, 5, 8, 2),
                List.of(1, 3, 4, 5, 6, 2),
                List.of(1, 3, 4, 5, 15, 2),
                List.of(1, 3, 4, 17, 21, 2),
                List.of(1, 3, 4, 26, 28, 32)
        );
    }

    @DisplayName("특정 등수의 로또의 상금을 가져올 수 있다.")
    @Test
    void 사용자_구매_로또_상금_가져오기_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    List<Integer> winningMoney = List.of(2000000000, 30000000, 1500000, 50000, 5000);
                    WinningLotto winningLotto = new WinningLotto(List.of(1, 3, 4, 5, 8, 2), 6);

                    for (int i = 1; i <= 5; i++) {
                        Lotto lotto = LottoPublisher.publish();
                        int money = lotto.calculateReturn(winningLotto);
                        assertThat(money).isEqualTo(winningMoney.get(i - 1));
                    }
                },
                List.of(1, 3, 4, 5, 8, 2),
                List.of(1, 3, 4, 5, 6, 2),
                List.of(1, 3, 4, 5, 15, 2),
                List.of(1, 3, 4, 17, 21, 2),
                List.of(1, 3, 4, 26, 28, 32)
        );
    }
}
