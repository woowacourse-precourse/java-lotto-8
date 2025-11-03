package lotto.domain;

import java.util.List;
import java.util.stream.Stream;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class ResultTest {
    @Test
    void 팩토리메서드_of로_인스턴스를_생성한다() {
        // given
        List<Lotto> parsedLottos = Stream.of("1,2,3,4,5,6", "1,2,3,10,11,12")
                .map(Lotto::fromInput)
                .toList();
        Lottos lottos = Lottos.from(parsedLottos);

        Lotto winningNumber = Lotto.fromInput("1,2,3,4,5,8");
        LottoNumber bonusNumber = LottoNumber.from(6);
        WinningCombination winningCombination = WinningCombination.of(winningNumber, bonusNumber);

        // when
        Result result = Result.of(lottos, winningCombination);

        // then
        assertThat(result.getResult().get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getResult().get(Rank.FIFTH)).isEqualTo(1);
    }

    @Test
    void 로또_결과로_받는_총_상금을_반환한다() {
        // given
        List<Lotto> parsedLottos = Stream.of("1,2,3,4,5,6", "1,2,3,10,11,12")
                .map(Lotto::fromInput)
                .toList();
        Lottos lottos = Lottos.from(parsedLottos);

        Lotto winningNumber = Lotto.fromInput("1,2,3,4,5,8");
        LottoNumber bonusNumber = LottoNumber.from(6);
        WinningCombination winningCombination = WinningCombination.of(winningNumber, bonusNumber);

        Result result = Result.of(lottos, winningCombination);

        // when
        long totalPrize = result.getPrize();

        // then
        assertThat(totalPrize).isEqualTo(Rank.SECOND.getPrize() + Rank.FIFTH.getPrize());
    }
}