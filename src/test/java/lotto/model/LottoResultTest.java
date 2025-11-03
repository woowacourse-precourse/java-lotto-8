package lotto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    LottoResult lottoResult;

    @BeforeEach
    void setUp() {
        // 당첨 번호: 1, 2, 3, 4, 5, 6
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        lottoResult = new LottoResult(winningLotto, bonusNumber);
    }

    @Test
    void 로또_6개모두일치시_1등처리() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        lottoResult.calculateResult(List.of(userLotto));

        Map<PrizeEnum, Integer> result = lottoResult.getResult();
        assertThat(result.get(PrizeEnum.FIRST_PRIZE)).isEqualTo(1);
    }

    @Test
    void 로또_5개일치_보너스일치시_2등처리() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        lottoResult.calculateResult(List.of(userLotto));

        Map<PrizeEnum, Integer> result = lottoResult.getResult();
        assertThat(result.get(PrizeEnum.SECOND_BONUS_PRIZE)).isEqualTo(1);
    }

    @Test
    void 로또_5개일치_보너스불일치시_3등처리() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        lottoResult.calculateResult(List.of(userLotto));

        Map<PrizeEnum, Integer> result = lottoResult.getResult();
        assertThat(result.get(PrizeEnum.SECOND_PRIZE)).isEqualTo(1);
    }

    @Test
    void 로또_4개일치시_4등처리() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 10, 11));
        lottoResult.calculateResult(List.of(userLotto));

        Map<PrizeEnum, Integer> result = lottoResult.getResult();
        assertThat(result.get(PrizeEnum.THIRD_PRIZE)).isEqualTo(1);
    }

    @Test
    void 로또_3개일치시_5등처리() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        lottoResult.calculateResult(List.of(userLotto));

        Map<PrizeEnum, Integer> result = lottoResult.getResult();
        assertThat(result.get(PrizeEnum.FOURTH_PRIZE)).isEqualTo(1);
    }

    @Test
    void 모든_경우_테스트() {
        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 9, 10)), // 4등
                new Lotto(List.of(1, 2, 3, 11, 12, 13)), // 5등
                new Lotto(List.of(40, 41, 42, 43, 44, 45)) // MISS
        );

        lottoResult.calculateResult(userLottos);
        Map<PrizeEnum, Integer> result = lottoResult.getResult();

        assertThat(result.get(PrizeEnum.FIRST_PRIZE)).isEqualTo(1);
        assertThat(result.get(PrizeEnum.SECOND_BONUS_PRIZE)).isEqualTo(1);
        assertThat(result.get(PrizeEnum.SECOND_PRIZE)).isEqualTo(1);
        assertThat(result.get(PrizeEnum.THIRD_PRIZE)).isEqualTo(1);
        assertThat(result.get(PrizeEnum.FOURTH_PRIZE)).isEqualTo(1);
        assertThat(result.get(PrizeEnum.MISS)).isEqualTo(1);
    }
}
