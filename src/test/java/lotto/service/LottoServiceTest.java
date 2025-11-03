package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;


class LottoServiceTest {
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외 발생함")
    @Test
    void 구입금액_단위_검증() {
        LottoService lottoService = new LottoService();

        assertThatThrownBy(() -> lottoService.issueLottos(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구입 금액이 0 이하이면 예외 발생함")
    @Test
    void 구입금액_음수_예외() {
        LottoService lottoService = new LottoService();

        assertThatThrownBy(() -> lottoService.issueLottos(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구매한 로또와 당첨 번호를 비교해 올바른 등수를 반환함")
    @Test
    void 당첨결과_계산_테스트() {
        LottoService service = new LottoService();

        // given
        List<Lotto> purchased = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등 (보너스 일치)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), //4등
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), //5등
                new Lotto(List.of(1, 2, 3, 4, 7, 8)), // 4개 + 보너스 번호 포함 → 4등
                new Lotto(List.of(1, 2, 3, 7, 8, 9)), // 3개 + 보너스 번호 포함 → 5등
                new Lotto(List.of(1, 2, 7, 10, 11, 12)), // 2개 + 보너스 번호 포함 → 낙첨
                new Lotto(List.of(1, 7, 10, 11, 12, 13)), // 1개 + 보너스 번호 포함 → 낙첨
                new Lotto(List.of(7, 8, 9, 10, 11, 12)), // 보너스만 일치 → 낙첨
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 전부 불일치 → 낙첨
        );

        service.setIssuedLottos(purchased);

        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        List<Rank> results = service.calculateResults(winning);

        // then
        assertThat(results).containsExactly(
                Rank.FIRST, Rank.SECOND, Rank.THIRD, Rank.FOURTH, Rank.FIFTH, Rank.FOURTH,
                Rank.FIFTH, Rank.NONE, Rank.NONE, Rank.NONE, Rank.NONE
        );
    }
}