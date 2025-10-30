package lotto.service;

import static lotto.exception.LottoErrorMessage.BONUS_NUMBER_OUT_OF_RANGE;
import static lotto.exception.LottoErrorMessage.DUPLICATED_LOTTO_NUMBER;
import static lotto.exception.LottoErrorMessage.WINNING_NUMBER_OUT_OF_RANGE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import org.junit.jupiter.api.Test;

class LottoWinServiceTest {

    @Test
    void 당첨_내역을_등수별로_집계한다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 10;

        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        List<Lotto> lottos = List.of(
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 10))), // 2등
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 44, 45))), // 4등
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 44, 45))), // 4등
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 43, 44, 45))) // 5등
        );

        // when
        Map<LottoRank, Integer> getRanks =
                lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos);

        // then
        assertThat(getRanks).isEqualTo(Map.of(
                LottoRank.SECOND_PLACE, 1,
                LottoRank.FOURTH_PLACE, 2,
                LottoRank.FIFTH_PLACE, 1
        ));
    }

    @Test
    void 당첨_되지_않은_경우_빈_결과를_반환한다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 10;

        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        List<Lotto> lottos = List.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when
        Map<LottoRank, Integer> getRanks =
                lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos);

        // then
        assertThat(getRanks).isEqualTo(Map.of());
    }

    @Test
    void 보너스_숫자의_범위가_유효하지_않다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 0;

        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        List<Lotto> lottos = List.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(BONUS_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @Test
    void 당첨_숫자의_범위가_유효하지_않다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 0;

        List<Integer> winningNumbers = List.of(0, 2, 3, 4, 5, 46);

        List<Lotto> lottos = List.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(WINNING_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @Test
    void 보너스_숫자가_당첨_숫자와_중복된다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 1;

        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        List<Lotto> lottos = List.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATED_LOTTO_NUMBER.getMessage());
    }

    @Test
    void 당첨_숫자들이_중복된다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 10;

        List<Integer> winningNumbers = List.of(1, 1, 2, 2, 3, 3);

        List<Lotto> lottos = List.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATED_LOTTO_NUMBER.getMessage());
    }
}