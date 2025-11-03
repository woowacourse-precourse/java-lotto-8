package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Result;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {

    @Test
    @DisplayName("로또 구매 시 올바른 수량 생성")
    void 로또_구매_수량_검증() {
        LottoService service = new LottoService();
        service.purchaseLotto(3000); // 3장 구매
        Lottos lottos = service.getPurchasedLottos();

        assertThat(lottos.size()).isEqualTo(3);
    }

    @Test
    @DisplayName("결과 계산 시 Result 객체 생성")
    void 로또_결과_계산_검증() {
        LottoService service = new LottoService();
        service.purchaseLotto(1000);

        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Result result = service.calculateResult(winningNumbers, bonusNumber);
        assertThat(result).isNotNull();
        assertThat(result.getResultMap()).isNotNull();
    }
}
