package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import lotto.dto.Lottos;
import org.junit.jupiter.api.Test;

class LottoServiceTest {

    LottoService lottoService = new LottoService();

    @Test
    void 가격에_맞게_로또를_발행함(){
        // given
        int price = 10_000;

        // when
        Lottos lottos = lottoService.issueLottos(price);

        // then
        assertThat(lottos.value()).hasSize(10);
    }


}