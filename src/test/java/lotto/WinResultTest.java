package lotto;

import lotto.model.Amount;
import lotto.model.LottoRank;
import lotto.model.WinResult;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class WinResultTest {
    @Test
    void 수익률은_당첨_금액과_구입_금액을_비교한다() {
        //given
        Map<LottoRank, Integer> map = new HashMap<>();
        map.put(LottoRank.FIFTH,1);
        WinResult winResult = new WinResult(map,1000);

        //when
        double rate = winResult.winRate();

        //then
        assertThat(rate).isEqualTo(500.0);
    }
}
