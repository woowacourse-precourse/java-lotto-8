package lotto.util;

import lotto.domain.amount.BuyAmount;
import lotto.domain.lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGameGeneratorTest {

    @DisplayName("로또 10000원어치를 구매하면 10개가 리스트에 저장된다.")
    @Test
    void test() {

        List<Lotto> lottoGameList = LottoGameGenerator.getLottoGameList(new BuyAmount(10000));

        assertThat(lottoGameList)
                .hasSize(10);

        assertThat(lottoGameList.getFirst())
                .isInstanceOf(Lotto.class);
    }

}