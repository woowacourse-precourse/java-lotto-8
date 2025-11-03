package lotto.lotto.entity;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.List;
import lotto.lotto.response.AnswerResponse;
import org.junit.jupiter.api.Test;

class LottoTest {
    @Test
    void 당첨_결과_2등() {
        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        AnswerResponse answer = new AnswerResponse(List.of(1, 2, 3, 4, 5, 8), 6);

        //when
        LottoResult value = lotto.calculateLottoWinningResult(answer);

        //then
        assertThat(value).isEqualTo(LottoResult.SECOND);
    }

    @Test
    void 당첨_결과_1등() {
        //given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        AnswerResponse answer = new AnswerResponse(List.of(1, 2, 3, 4, 5, 6), 7);

        //when
        LottoResult value = lotto.calculateLottoWinningResult(answer);

        //then
        assertThat(value).isEqualTo(LottoResult.FIRST);
    }

}