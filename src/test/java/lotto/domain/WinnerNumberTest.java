package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinnerNumberTest {
    @Test
    @DisplayName("당첨번호 객체를 생성한다.")
    void 당첨_번호_생성() {
        WinnerNumber winnerNumber = new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(7));
        assertThat(winnerNumber).isNotNull();
    }

    @Test
    @DisplayName("보너스 번호값이 이미 당첨번호에 있을 시 예외가 발생한다.")
    void 당첨_번호와_보너스_번호_중복시_예외() {
        assertThatThrownBy(() -> new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨번호와 로또 번호를 비교한다.")
    void 당첨_정보_비교() {
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 6));
        WinnerNumber winnerNumber = new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(7));

        assertThat(winnerNumber.findLottoReward(lotto)).isEqualTo(LottoReward.FIRST);
    }

    @Test
    @DisplayName("로또 번호에 보너스 번호가 포함되어 있는지 비교한다.")
    void 보너스_번호_포함_여부_확인() {
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 7));
        WinnerNumber winnerNumber = new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(7));

        assertThat(winnerNumber.hasBonusNumber(lotto)).isTrue();
    }

    @Test
    @DisplayName("5개의 번호가 동일하고, 보너스 번호까지 포함되어 있을 경우 2등이다.")
    void 보너스_번호_포함할_경우_2등_확인() {
        Lotto second = Lotto.from(List.of(1, 2, 3, 4, 5, 7));
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 17));
        WinnerNumber winnerNumber = new WinnerNumber(Lotto.from(List.of(1, 2, 3, 4, 5, 6)), new LottoNumber(7));

        assertThat(winnerNumber.findLottoReward(second)).isEqualTo(LottoReward.SECOND);
        assertThat(winnerNumber.findLottoReward(lotto)).isEqualTo(LottoReward.THIRD);
    }
}
