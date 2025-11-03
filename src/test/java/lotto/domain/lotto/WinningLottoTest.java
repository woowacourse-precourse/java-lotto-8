package lotto.domain.lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.constant.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {
    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        this.winningLotto = new WinningLotto(lotto, 7);
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호에 포함되면 예외 발생")
    void duplicateBonusThrows() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(lotto, 6))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining(ErrorMessage.ERROR_PRE_MESSAGE);
    }

    @Test
    @DisplayName("등수 계산: 6개 일치면 1등")
    void rankFirst() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoGrade grade = winningLotto.calculateRank(lotto.getNumbers());

        assertThat(grade).isEqualTo(LottoGrade.FIRST_GRADE);
    }

    @Test
    @DisplayName("등수 계산: 5개+보너스면 2등, 5개면 3등")
    void rankSecondAndThird() {
        Lotto secondLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto thirdLotto = new Lotto(List.of(1, 2, 3, 4, 5, 10));

        LottoGrade second = winningLotto.calculateRank(secondLotto.getNumbers());
        LottoGrade third = winningLotto.calculateRank(thirdLotto.getNumbers());

        assertThat(second).isEqualTo(LottoGrade.SECOND_GRADE);
        assertThat(third).isEqualTo(LottoGrade.THIRD_GRADE);
    }

    @Test
    @DisplayName("등수 계산: 0개면 MISS")
    void rankMISS() {
        Lotto missLotto = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        LottoGrade lottoGrade = winningLotto.calculateRank(missLotto.getNumbers());
        assertThat(lottoGrade).isEqualTo(LottoGrade.MISS_GRADE);
    }
}
