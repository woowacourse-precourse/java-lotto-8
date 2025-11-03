package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Optional;
import lotto.helper.TestLottoFactory;
import org.junit.jupiter.api.Test;

class WinningLottosTest {

    @Test
    void 당첨로또정상_생성() {
        Lotto lotto = TestLottoFactory.create(1, 2, 3, 4, 5, 6);

        assertThatCode(() -> new WinningLottos(lotto, new LottoNumber(7))).doesNotThrowAnyException();
    }

    @Test
    void 당첨번호에_보너스번호가_존재하는지() {
        Lotto lotto = TestLottoFactory.create(1, 2, 3, 4, 5, 6);

        assertThatIllegalArgumentException().isThrownBy(() -> new WinningLottos(lotto, new LottoNumber(1)));
    }

    @Test
    void 당첨번호_랭크_매칭() {
        Lotto lotto = TestLottoFactory.create(1, 2, 3, 4, 5, 6);
        WinningLottos winningLottos = new WinningLottos(lotto, new LottoNumber(7));

        Optional<Rank> rank = winningLottos.match(TestLottoFactory.create(1, 2, 3, 4, 5, 7));

        assertThat(rank).contains(Rank.SECOND);
    }
}
