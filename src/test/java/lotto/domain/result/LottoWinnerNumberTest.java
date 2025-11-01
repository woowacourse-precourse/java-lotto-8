package lotto.domain.result;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.domain.result.LottoRank.FIFTH;
import static lotto.domain.result.LottoRank.SECOND;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoWinnerNumberTest {

    @DisplayName("보너스 번호가 최초 입력 6자리 번호와 겹치면 예외 발생")
    @Test
    void 보너스_번호가_최초_입력_6자리_번호와_겹치면_예외_발생() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoBonusNumber bonusNumber = new LottoBonusNumber(6);

        assertThatThrownBy(() -> new LottoWinnerNumber(lotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("메인 번호 5개가 있고 보너스번호 1개가 있다면 2를 반환한다.")
    @Test
    void 메인_번호_5개가_있고_보너스번호_1개가_있다면_2를_반환한다() {
        Lotto winnerNumber = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoBonusNumber bonusNumber = new LottoBonusNumber(7);
        LottoWinnerNumber lottoWinnerNumber = new LottoWinnerNumber(winnerNumber, bonusNumber);

        Lotto matchNumber = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        assertThat(lottoWinnerNumber.getLottoMatchRank(matchNumber))
                .isEqualTo(SECOND);
    }

    @DisplayName("메인 번호 3개가 있다면 5를 반환한다.")
    @Test
    void 메인_번호_3개가_있다면_5를_반환한다() {
        Lotto winnerNumber = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoBonusNumber bonusNumber = new LottoBonusNumber(7);
        LottoWinnerNumber lottoWinnerNumber = new LottoWinnerNumber(winnerNumber, bonusNumber);

        Lotto matchNumber = new Lotto(List.of(1, 2, 3, 43, 44, 45));
        assertThat(lottoWinnerNumber.getLottoMatchRank(matchNumber))
                .isEqualTo(FIFTH);
    }

}