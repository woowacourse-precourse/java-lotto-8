package lotto.service;

import lotto.domain.LottoTickets;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoServiceTest {
    private LottoService lottoService;

    @BeforeEach
    void setUp() {
        lottoService = new LottoService();
    }

    @Test
    void 구입_금액으로_로또를_구매할_수_있다() {
        LottoTickets lottoTickets = lottoService.purchaseLotto("8000");
        assertThat(lottoTickets.getLottoTickets()).hasSize(8);
    }

    @Test
    void 구입_금액이_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.purchaseLotto("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액이_0원_이하면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.purchaseLotto("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.purchaseLotto("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨_번호와_보너스_번호로_당첨_로또를_생성할_수_있다() {
        WinningLotto winningLotto = lottoService.createWinningLotto("1,2,3,4,5,6", "7");

        assertThat(winningLotto.getWinningLotto().getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        assertThat(winningLotto.getBonusNumber().getNumber()).isEqualTo(7);
    }

    @Test
    void 당첨_번호가_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,a", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨_번호가_6개가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨_번호에_1보다_작은_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("0,1,2,3,4,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨_번호에_45보다_큰_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,46", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,6", "a"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_1보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,6", "0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_45보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,6", "46"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.createWinningLotto("1,2,3,4,5,6", "6"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
