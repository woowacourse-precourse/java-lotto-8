package lotto.domain.lotto;

import lotto.domain.common.Quantity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;


class LottosTest {

    private static WinningLotto winningLotto(int bonusNumber) {
        return WinningLotto.of(List.of(1, 2, 3, 4, 5, 6), bonusNumber);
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
        return Stream.of(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 4, 5, 7),
                        List.of(1, 2, 3, 4, 5, 8), List.of(1, 2, 3, 4, 8, 9),
                        List.of(1, 2, 3, 8, 9, 10), List.of(1, 2, 3, 8, 9, 10))
                .map(Lotto::new)
                .toList();
    }

    @Test
    @DisplayName("당첨순위 및 당첨_갯수_테스트")
    void 당첨순위_및_당첨_갯수_테스트() {
        // give
        Lottos lottos = new Lottos(lottoTickets(), winningLotto(7));

        // when
        List<WinningPlaceCount> winningPlaceCounts = lottos.winningPlaceCounts();

        // then
        List<WinningPlaceCount> expected = List.of(new WinningPlaceCount(WinningPlace.FIRST, Quantity.one()),
                new WinningPlaceCount(WinningPlace.SECOND, Quantity.one()),
                new WinningPlaceCount(WinningPlace.THIRD, Quantity.one()),
                new WinningPlaceCount(WinningPlace.FOURTH, Quantity.one()),
                new WinningPlaceCount(WinningPlace.FIFTH, Quantity.from(2L)));

        assertThat(winningPlaceCounts).isEqualTo(expected);


    }

}
