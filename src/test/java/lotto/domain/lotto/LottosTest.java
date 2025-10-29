package lotto.domain.lotto;

import lotto.domain.common.Quantity;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;


class LottosTest {

    private static WinningLotto winningLotto() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        return WinningLotto.of(lotto).with(new BonusNumber(7));
    }

    private static LottoTickets lottoTickets() {
        return createLotto().stream()
                .map(LottoTicket::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), LottoTickets::new));
    }

    /*
              등수: 카운트
                1 : 1
                2 : 1
                3 : 1
                4 : 1
                5 : 2
     */

    private static List<Lotto> createLotto() {
        List<List<Integer>> accumulator = new ArrayList<>();
        accumulator.add(List.of(1, 2, 3, 4, 5, 6));
        accumulator.add(List.of(1, 2, 3, 4, 5, 7));
        accumulator.add(List.of(1, 2, 3, 4, 5, 8));
        accumulator.add(List.of(1, 2, 3, 4, 8, 9));
        accumulator.add(List.of(1, 2, 3, 8, 9, 10));
        accumulator.add(List.of(1, 2, 3, 8, 9, 10));
        return accumulator.stream()
                .map(Lotto::new)
                .toList();
    }

    @Test
    @DisplayName("당첨순위 및 당첨_갯수_테스트")
    void 당첨순위_및_당첨_갯수_테스트() {
        // give
        Lottos lottos = new Lottos(lottoTickets(), winningLotto());

        // when
        Map<WinningPlace, Quantity> winningPlaceQuantityMap = lottos.winningPlaceStatistics();

        // then
        HashMap<WinningPlace, Quantity> expected = new HashMap<>();
        expected.put(WinningPlace.FIRST_PLACE, Quantity.one());
        expected.put(WinningPlace.SECOND_PLACE, Quantity.one());
        expected.put(WinningPlace.THIRD_PLACE, Quantity.one());
        expected.put(WinningPlace.FOURTH_PLACE, Quantity.one());
        expected.put(WinningPlace.FIFTH_PLACE, Quantity.from(2L));

        assertThat(winningPlaceQuantityMap)
                .isEqualTo(expected);
    }

}
