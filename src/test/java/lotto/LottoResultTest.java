package lotto;

import lotto.service.Lotto;
import lotto.service.LottoResult;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoResultTest {
    @Test
    void 맞춘_숫자가_6개인_경우_1위에_해당한다() {
        assertThat(LottoResult.of(6, false))
                .isEqualTo(LottoResult.FIRST);
    }

    @Test
    void 맞춘_숫자가_5개이고_보너스_번호를_맞춘_경우_2위에_해당한다() {
        assertThat(LottoResult.of(5, true))
                .isEqualTo(LottoResult.SECOND);
    }

    @Test
    void 맞춘_숫자가_5개이고_보너스_번호를_못_맞춘_경우_3위에_해당한다() {
        assertThat(LottoResult.of(5, false))
                .isEqualTo(LottoResult.THIRD);
    }

    @Test
    void 맞춘_숫자가_4개인_경우_4위에_해당한다() {
        assertThat(LottoResult.of(4, false))
                .isEqualTo(LottoResult.FOURTH);
    }

    @Test
    void 맞춘_숫자가_3개인_경우_5위에_해당한다() {
        assertThat(LottoResult.of(3, false))
                .isEqualTo(LottoResult.FIFTH);
    }

    @Test
    void 맞춘_숫자가_3개_이하인_경우_순위에_없다() {
        assertThat(LottoResult.of(2, false))
                .isEqualTo(LottoResult.NONE);
    }

}
