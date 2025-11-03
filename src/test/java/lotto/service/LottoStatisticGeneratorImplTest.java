package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoGrade;
import lotto.domain.lotto.Lottos;
import lotto.domain.lotto.WinningLotto;
import lotto.dto.response.LottoStatisticDto;
import lotto.service.statistic.LottoStatisticGenerator;
import lotto.service.statistic.LottoStatisticGeneratorImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoStatisticGeneratorImplTest {
    private LottoStatisticGenerator lottoStatisticGenerator;

    @BeforeEach
    void setUp() {
        lottoStatisticGenerator = new LottoStatisticGeneratorImpl();
    }

    @Test
    @DisplayName("로또 리스트와 당첨 번호로 등수 집계를 생성한다")
    void createStatistic() {
        Lottos lottos = Lottos.from(List.of(
            new Lotto(List.of(1, 2, 3, 4, 5, 6)),
            new Lotto(List.of(1, 2, 3, 4, 5, 7))
        ));
        WinningLotto winning = new WinningLotto(new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        LottoStatisticDto dto = lottoStatisticGenerator.createLottoStatistic(lottos, winning);

        assertThat(dto.lottoGradeIntegerMap().get(LottoGrade.FIRST_GRADE)).isEqualTo(1);
        assertThat(dto.lottoGradeIntegerMap().get(LottoGrade.SECOND_GRADE)).isEqualTo(1);
    }
}
