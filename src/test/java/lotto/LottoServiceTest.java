package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoPrize;
import lotto.service.LottoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void setup() {
        lottoService = new LottoService();
    }

    @ParameterizedTest
    @ValueSource(ints = {1000, 5000, 10000, 100000})
    void 구입_금액에_해당하는_만큼_로또를_생성한다(int price) {
        List<Lotto> lottos = lottoService.generateLottos(price);

        assertThat(lottos).hasSize(price / 1000);
    }

    @Test
    void 로또_리스트와_당첨_번호에_대한_당첨_결과를_계산한다() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        List<Lotto> lottos = List.of(
                // 1등 : 6개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                // 2등 : 5개 일치, 보너스 번호 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                // 3등 : 5개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                // 4등 : 4개 일치
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),
                // 5등 : 3개 일치
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                // 5등 : 3개 일치
                new Lotto(List.of(1, 2, 3, 11, 12, 13)),
                // 꽝 : 2개 일치
                new Lotto(List.of(1, 2, 8, 9, 10, 11)),
                // 꽝 : 0개 일치
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );

        Map<LottoPrize, Integer> result = lottoService.getLottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.get(LottoPrize.FIRST)).isEqualTo(1);
        assertThat(result.get(LottoPrize.SECOND)).isEqualTo(1);
        assertThat(result.get(LottoPrize.THIRD)).isEqualTo(1);
        assertThat(result.get(LottoPrize.FOURTH)).isEqualTo(1);
        assertThat(result.get(LottoPrize.FIFTH)).isEqualTo(2);
        assertThat(result.get(LottoPrize.NONE)).isEqualTo(2);
    }

    @Test
    void 수익률을_계산한다() {
        Map<LottoPrize, Integer> lottoResult = Map.of(
                LottoPrize.FIRST, 0,
                LottoPrize.SECOND, 0,
                LottoPrize.THIRD, 0,
                LottoPrize.FOURTH, 1,
                LottoPrize.FIFTH, 0,
                LottoPrize.NONE, 0
        );
        int purchasePrice = 5000;

        assertThat(lottoService.computeReturnRate(lottoResult, purchasePrice)).isEqualTo(1000.0);
    }
}
