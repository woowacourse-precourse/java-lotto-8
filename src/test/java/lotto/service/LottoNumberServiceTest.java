package lotto.service;

import lotto.domain.Lottos;
import lotto.domain.Money;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoNumberServiceTest {

    LottoNumberService lottoNumberService;

    @BeforeEach
    void init(){
        lottoNumberService = new LottoNumberService();
    }

    @Test
    void 로또번호_가져오는_기능_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    Money given = new Money(8000);
                    Lottos lottos = lottoNumberService.createLottos(given);
                    assertThat(lottos.getLottosPrintFormat()).contains(
                            "[8, 21, 23, 41, 42, 43]",
                            "[3, 5, 11, 16, 32, 38]",
                            "[7, 11, 16, 35, 36, 44]",
                            "[1, 8, 11, 31, 41, 42]",
                            "[13, 14, 16, 38, 42, 45]",
                            "[7, 11, 30, 40, 42, 43]",
                            "[2, 13, 22, 32, 38, 45]",
                            "[1, 3, 5, 14, 22, 45]"
                    );
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    void 발급_수량_체크() {
        //given
        Money given = new Money(13000);
        int exp = 13;
        //when
        Lottos result = lottoNumberService.createLottos(given);
        //then
        System.out.println(result.getLottosPrintFormat());
        Assertions.assertThat(result.getLottosCount()).isEqualTo(13);

    }
}