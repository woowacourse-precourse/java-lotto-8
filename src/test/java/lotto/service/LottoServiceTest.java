package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoCheckHistory;
import lotto.dto.LottoWinningNumber;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoServiceTest {
    @Test
    void 로또_검사_테스트(){
        LottoService lottoService = new LottoService();
        List<Lotto> lottoList = new ArrayList<>(List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(11,21,31,41,51,61))
        ));

        LottoWinningNumber winningNumber = new LottoWinningNumber(new Lotto(List.of(1,11,31,32,6,5)), 41);

        assertThat(lottoService.check(lottoList, winningNumber))
                .isEqualTo(new LottoCheckHistory(List.of(5)));
    }
}
