package lotto.domain;

import lotto.constant.LottoConstant;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;

class LottoCheckHistoryTest {
    @Test
    void 로또_결과_집계_테스트(){
        LottoCheckHistory history1 = new LottoCheckHistory(List.of(1));
        assertThat(history1.countGroupByRank()).isEqualTo(List.of(1,0,0,0,0));

        LottoCheckHistory history2 = new LottoCheckHistory(List.of(1,2,2,3,3,3,4,4,4,4));
        assertThat(history2.countGroupByRank()).isEqualTo(List.of(1,2,3,4,0));

        LottoCheckHistory history3 = new LottoCheckHistory(List.of());
        assertThat(history3.countGroupByRank()).isEqualTo(List.of(0,0,0,0,0));
    }

    @Test
    void 로또_결과_총수익_테스트(){
        LottoCheckHistory history1 = new LottoCheckHistory(List.of(1));
        assertThat(history1.getTotalRevenue()).isEqualTo(LottoConstant.RANK_1_PRIZE);

        LottoCheckHistory history2 = new LottoCheckHistory(List.of(5,5,5));
        assertThat(history2.getTotalRevenue()).isEqualTo(LottoConstant.RANK_5_PRIZE * 3);

        LottoCheckHistory history3 = new LottoCheckHistory(List.of());
        assertThat(history3.getTotalRevenue()).isEqualTo(0);
    }
}
