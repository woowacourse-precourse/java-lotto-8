package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoStoreTest {

    /*
    * 구매 장수만큼 로또가 생성되고
    * 각 로또마다 6개의 숫자로 구성되는지 테스트
    */
    @Test
    void 로또_정상_구매() {
        // given
        LottoStore store = new LottoStore();

        // when
        List<Lotto> lottos = store.buyAuto(5);
        int numCountInLotto = lottos.getFirst().getNumbers().size();

        // then
        assertThat(lottos.size()).isEqualTo(5);
        assertThat(numCountInLotto).isEqualTo(6);
    }
}